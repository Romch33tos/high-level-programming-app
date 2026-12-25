package com.romch33tos.accesscontrol.infrastructure.persistence.jpa.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "resources")
class ResourceJpaEntity(

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  var id: Int? = null,

  @Column(name = "name", nullable = false, length = 50)
  var name: String = "",

  @Column(name = "parent_path", nullable = false, length = 255)
  var parentPath: String = "",

  @Column(name = "max_volume", nullable = false)
  var maxVolume: Int = 0

)
