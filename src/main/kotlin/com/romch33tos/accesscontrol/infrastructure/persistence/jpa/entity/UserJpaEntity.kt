package com.romch33tos.accesscontrol.infrastructure.persistence.jpa.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "users")
class UserJpaEntity(

  @Id
  @Column(name = "login", nullable = false, length = 50)
  var login: String = "",

  @Column(name = "salt_hex", nullable = false, length = 128)
  var saltHex: String = "",

  @Column(name = "password_hash_hex", nullable = false, length = 128)
  var passwordHashHex: String = ""

)
