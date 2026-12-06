package com.romch33tos.accesscontrol.infrastructure.persistence.jpa.repository

import com.romch33tos.accesscontrol.infrastructure.persistence.jpa.entity.ResourceJpaEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface ResourceJpaRepository : JpaRepository<ResourceJpaEntity, Int> {

  fun findByNameAndParentPath(name: String, parentPath: String): ResourceJpaEntity?

  fun existsByName(name: String): Boolean

}
