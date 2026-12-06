package com.romch33tos.accesscontrol.infrastructure.persistence.jpa.repository

import com.romch33tos.accesscontrol.infrastructure.persistence.jpa.entity.AccessRuleJpaEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface AccessRuleJpaRepository : JpaRepository<AccessRuleJpaEntity, Int> {

  fun findAllByUserLogin(login: String): List<AccessRuleJpaEntity>

  fun findByUserLoginAndResourcePath(login: String, resourcePath: String): AccessRuleJpaEntity?

}
