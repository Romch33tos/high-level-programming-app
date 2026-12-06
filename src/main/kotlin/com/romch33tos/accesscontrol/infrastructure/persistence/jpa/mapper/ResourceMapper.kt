package com.romch33tos.accesscontrol.infrastructure.persistence.jpa.mapper

import com.romch33tos.accesscontrol.domain.model.Resource
import com.romch33tos.accesscontrol.infrastructure.persistence.jpa.entity.ResourceJpaEntity

object ResourceMapper {

  fun toDomain(entity: ResourceJpaEntity): Resource = Resource(
    name = entity.name,
    parentPath = entity.parentPath,
    maxVolume = entity.maxVolume
  )

  fun toEntity(domain: Resource): ResourceJpaEntity = ResourceJpaEntity(
    id = null,
    name = domain.name,
    parentPath = domain.parentPath,
    maxVolume = domain.maxVolume
  )

}
