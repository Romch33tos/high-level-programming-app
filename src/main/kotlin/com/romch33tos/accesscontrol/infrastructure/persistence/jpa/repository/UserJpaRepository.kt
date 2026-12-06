package com.romch33tos.accesscontrol.infrastructure.persistence.jpa.repository

import com.romch33tos.accesscontrol.infrastructure.persistence.jpa.entity.UserJpaEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface UserJpaRepository : JpaRepository<UserJpaEntity, String> {

  fun findByLogin(login: String): UserJpaEntity?

}
