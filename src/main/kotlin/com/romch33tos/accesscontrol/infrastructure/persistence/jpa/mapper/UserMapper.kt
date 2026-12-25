package com.romch33tos.accesscontrol.infrastructure.persistence.jpa.mapper

import com.romch33tos.accesscontrol.domain.model.ByteArrayValue
import com.romch33tos.accesscontrol.domain.model.PasswordHash
import com.romch33tos.accesscontrol.domain.model.User
import com.romch33tos.accesscontrol.infrastructure.persistence.jpa.entity.UserJpaEntity
import com.romch33tos.accesscontrol.infrastructure.utils.hexToBytes

object UserMapper {

  fun toDomain(entity: UserJpaEntity): User = User(
    login = entity.login,
    salt = ByteArrayValue(entity.saltHex.hexToBytes()),
    passwordHash = PasswordHash(entity.passwordHashHex.hexToBytes())
  )

  fun toEntity(domain: User): UserJpaEntity = UserJpaEntity(
    login = domain.login,
    saltHex = domain.salt.content().toHex(),
    passwordHashHex = domain.passwordHash.toByteArray().toHex()
  )

  private fun ByteArray.toHex(): String = joinToString("") { "%02x".format(it) }

}
