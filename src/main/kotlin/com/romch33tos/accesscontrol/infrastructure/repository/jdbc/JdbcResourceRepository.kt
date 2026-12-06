package com.romch33tos.accesscontrol.infrastructure.repository.jdbc

import com.romch33tos.accesscontrol.domain.model.Resource
import com.romch33tos.accesscontrol.domain.repository.ResourceRepository
import org.springframework.context.annotation.Profile
import org.springframework.stereotype.Repository
import java.sql.SQLException
import javax.sql.DataSource

@Repository
@Profile("!jpa")
class JdbcResourceRepository(
  private val dataSource: DataSource
) : ResourceRepository {

  override fun findResource(path: String): Resource? {
    val sql = "SELECT name, parent_path, max_volume FROM resources"
    try {
      dataSource.connection.use { conn ->
        conn.createStatement().use { stmt ->
          stmt.executeQuery(sql).use { rs ->
            while (rs.next()) {
              val resource = Resource(
                name = rs.getString("name"),
                parentPath = rs.getString("parent_path"),
                maxVolume = rs.getInt("max_volume")
              )
              if (resource.fullPath == path) {
                return resource
              }
            }
          }
        }
      }
    } catch (e: SQLException) {
      throw DatabaseQueryException("Ошибка SQL-запроса при поиске ресурса", e)
    }
    return null
  }
}
