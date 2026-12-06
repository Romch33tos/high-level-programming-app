# План слоя данных на JPA и Flyway

## 1. Назначение

Документ описывает реализацию слоя данных в проекте после перехода с ручного JDBC на JPA/Hibernate и систему миграций Flyway. Предыдущий план (JDBC) сохранён в `docs/sql-plan.md` как исторический артефакт.

## 2. Архитектурное решение

Реализация выполнена по принципам Clean Architecture: доменный слой не зависит от JPA. JPA-сущности, Spring Data репозитории, мапперы и адаптеры размещены в инфраструктурном слое.

### 2.1. Структура пакетов

```text
infrastructure/persistence/jpa/
├── entity/       # JPA-сущности (UserJpaEntity, ResourceJpaEntity, AccessRuleJpaEntity)
├── repository/   # Spring Data JPA репозитории (UserJpaRepository, ResourceJpaRepository, AccessRuleJpaRepository)
└── mapper/       # Мапперы домен ↔ JPA-сущность (UserMapper, ResourceMapper, AccessRuleMapper)

infrastructure/repository/jpa/
├── JpaUserRepository.kt       # Адаптер доменного UserRepository
├── JpaResourceRepository.kt   # Адаптер доменного ResourceRepository
└── JpaRuleRepository.kt       # Адаптер доменного RuleRepository
```

Доменные интерфейсы (`domain/repository/*`) не изменены. Сервисы (`AccessService`, `DefaultAuthenticator`) не изменены. Подмена реализации происходит через профиль Spring.

### 2.2. Переключение реализаций

- **Профиль `jpa`** — активны JPA-адаптеры (`@Profile("jpa")`).
- **Без профиля** (или любой другой профиль) — активны JDBC-репозитории (`@Profile("!jpa")`).
- **In-memory реализации** (`Storage*Repository`) сохранены для тестов и не участвуют в DI.

## 3. Схема базы данных

Схема управляется исключительно Flyway. Hibernate работает в режиме `validate` и не создаёт таблицы.

### 3.1. Миграции

```text
src/main/resources/db/migration/
├── V1__init.sql            # Создание таблиц users, resources, access_rules
├── V2__add_relations.sql   # Внешний ключ access_rules.login → users.login, индексы
└── V3__seed_data.sql       # Тестовые данные (alice, bob, carol, ресурсы, правила)
```

### 3.2. Сущности и связи

- **`users`** — `login` (PK), `salt_hex`, `password_hash_hex`.
- **`resources`** — `id` (PK, `AUTO_INCREMENT`), `name`, `parent_path`, `max_volume`.
- **`access_rules`** — `id` (PK, `AUTO_INCREMENT`), `login` (FK → `users.login`, `ON DELETE CASCADE`), `resource_path`, `can_read`, `can_write`, `can_execute`.

Связь `users` → `access_rules` — «один ко многим» (`@ManyToOne` в `AccessRuleJpaEntity`). Связь `resources` → `access_rules` логическая (по строковому пути), физического FK нет, что соответствует иерархической природе ресурсов.

## 4. Маппинг домен ↔ JPA

| Домен | JPA-сущность | Особенности |
| :--- | :--- | :--- |
| `User` (`login`, `salt: ByteArrayValue`, `passwordHash: PasswordHash`) | `UserJpaEntity` (`login`, `saltHex`, `passwordHashHex`) | Hex-конвертация в `UserMapper` |
| `Resource` (`name`, `parentPath`, `maxVolume`) | `ResourceJpaEntity` (`id`, `name`, `parentPath`, `maxVolume`) | `id` в домене отсутствует, игнорируется |
| `AccessRule` (`login`, `resourcePath`, `canRead`, `canWrite`, `canExecute`) | `AccessRuleJpaEntity` (`id`, `user: UserJpaEntity`, `resourcePath`, ...) | `login` разворачивается из `user.login`; `@EntityGraph` для загрузки `user` |

## 5. Сборка и запуск

### 5.1. Подготовка и сборка проекта

Перед первым запуском с Flyway рекомендуется удалить локальную БД (`./data`), чтобы миграции применились с нуля:

**PowerShell:**
```powershell
Remove-Item -Recurse -Force data -ErrorAction SilentlyContinue
.\mvnw.cmd clean package -DskipTests
```

**CMD (Командная строка Windows):**
```cmd
rmdir /s /q data
mvnw.cmd clean package -DskipTests
```

### 5.2. JDBC-режим (по умолчанию)

```bash
java -jar target/access-control-app-1.0.0.jar --login=alice --password=... --resource=A --action=READ --volume=10
```

### 5.3. JPA-режим

```bash
java -jar target/access-control-app-1.0.0.jar --spring.profiles.active=jpa --login=alice --password=... --resource=A --action=READ --volume=10
```

## 6. Соблюдение принципов

- **SOLID**: доменные интерфейсы не менялись, адаптеры реализуют их (Dependency Inversion). Мапперы — единственная ответственность (SRP).
- **Clean Architecture**: домен не зависит от JPA; JPA-сущности и Spring Data репозитории — в инфраструктурном слое.
- **Без Lombok**: все конструкторы, геттеры и сеттеры сгенерированы Kotlin-компилятором или написаны явно.
