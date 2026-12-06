package com.romch33tos.accesscontrol.infrastructure.repository.jpa

import com.romch33tos.accesscontrol.domain.model.User
import com.romch33tos.accesscontrol.domain.repository.UserRepository
import com.romch33tos.accesscontrol.domain.service.PasswordHasher
import com.romch33tos.accesscontrol.infrastructure.persistence.jpa.mapper.UserMapper
import com.romch33tos.accesscontrol.infrastructure.persistence.jpa.repository.UserJpaRepository
import org.springframework.context.annotation.Profile
import org.springframework.stereotype.Repository
import java.security.MessageDigest

@Repository
@Profile("jpa")
class JpaUserRepository(
  private val users: UserJpaRepository,
  private val hasher: PasswordHasher
) : UserRepository {

  override fun findUser(login: String): User? =
    users.findByLogin(login)?.let(UserMapper::toDomain)

  override fun verifyPassword(user: User, password: String): Boolean {
    val actual = hasher.hash(password, user.salt.content())
    return MessageDigest.isEqual(actual, user.passwordHash.toByteArray())
  }

}
