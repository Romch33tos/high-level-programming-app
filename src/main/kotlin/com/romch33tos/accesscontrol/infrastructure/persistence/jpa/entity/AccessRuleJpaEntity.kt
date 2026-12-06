package com.romch33tos.accesscontrol.infrastructure.persistence.jpa.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table

@Entity
@Table(name = "access_rules")
class AccessRuleJpaEntity(

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  var id: Int? = null,

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "login", nullable = false, referencedColumnName = "login")
  var user: UserJpaEntity? = null,

  @Column(name = "resource_path", nullable = false, length = 255)
  var resourcePath: String = "",

  @Column(name = "can_read", nullable = false)
  var canRead: Boolean = false,

  @Column(name = "can_write", nullable = false)
  var canWrite: Boolean = false,

  @Column(name = "can_execute", nullable = false)
  var canExecute: Boolean = false

)
