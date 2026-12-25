package com.romch33tos.accesscontrol.infrastructure.repository.jpa

import com.romch33tos.accesscontrol.domain.model.Resource
import com.romch33tos.accesscontrol.domain.model.ResourcePath
import com.romch33tos.accesscontrol.domain.repository.ResourceRepository
import com.romch33tos.accesscontrol.infrastructure.persistence.jpa.mapper.ResourceMapper
import com.romch33tos.accesscontrol.infrastructure.persistence.jpa.repository.ResourceJpaRepository
import org.springframework.context.annotation.Profile
import org.springframework.stereotype.Repository

@Repository
@Profile("jpa")
class JpaResourceRepository(
  private val resources: ResourceJpaRepository
) : ResourceRepository {

  override fun findResource(path: String): Resource? {
    val resourcePath = ResourcePath.parse(path) ?: return null
    val segments = resourcePath.segments
    val name = segments.last()
    val parentPath = segments.dropLast(1).joinToString(".")
    return resources.findByNameAndParentPath(name, parentPath)?.let(ResourceMapper::toDomain)
  }

}
