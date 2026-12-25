package com.romch33tos.accesscontrol.infrastructure.repository.jpa

import com.romch33tos.accesscontrol.domain.model.AccessRule
import com.romch33tos.accesscontrol.domain.model.ResourcePath
import com.romch33tos.accesscontrol.domain.repository.RuleRepository
import com.romch33tos.accesscontrol.domain.service.EffectiveRuleResolver
import com.romch33tos.accesscontrol.infrastructure.persistence.jpa.mapper.AccessRuleMapper
import com.romch33tos.accesscontrol.infrastructure.persistence.jpa.repository.AccessRuleJpaRepository
import org.springframework.context.annotation.Profile
import org.springframework.stereotype.Repository

@Repository
@Profile("jpa")
class JpaRuleRepository(
  private val rules: AccessRuleJpaRepository,
  private val resolver: EffectiveRuleResolver
) : RuleRepository {

  override fun findEffectiveRule(login: String, resourcePath: String): AccessRule? {
    val path = ResourcePath.parse(resourcePath) ?: return null
    val domainRules: List<AccessRule> = rules.findAllByUserLogin(login).map(AccessRuleMapper::toDomain)
    return resolver.resolve(domainRules, login, path)
  }

}
