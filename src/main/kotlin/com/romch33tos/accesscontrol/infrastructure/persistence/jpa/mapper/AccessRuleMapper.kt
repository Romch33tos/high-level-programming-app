package com.romch33tos.accesscontrol.infrastructure.persistence.jpa.mapper

import com.romch33tos.accesscontrol.domain.model.AccessRule
import com.romch33tos.accesscontrol.infrastructure.persistence.jpa.entity.AccessRuleJpaEntity
import com.romch33tos.accesscontrol.infrastructure.persistence.jpa.entity.UserJpaEntity

object AccessRuleMapper {

  fun toDomain(entity: AccessRuleJpaEntity): AccessRule = AccessRule(
    login = requireNotNull(entity.user) { "AccessRuleJpaEntity.user is null" }.login,
    resourcePath = entity.resourcePath,
    canRead = entity.canRead,
    canWrite = entity.canWrite,
    canExecute = entity.canExecute
  )

  fun toEntity(domain: AccessRule, user: UserJpaEntity): AccessRuleJpaEntity = AccessRuleJpaEntity(
    id = null,
    user = user,
    resourcePath = domain.resourcePath,
    canRead = domain.canRead,
    canWrite = domain.canWrite,
    canExecute = domain.canExecute
  )

}
