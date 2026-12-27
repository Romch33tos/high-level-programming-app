package com.romch33tos.accesscontrol.presentation.cli

import kotlinx.cli.ArgParser
import kotlinx.cli.ArgType
import kotlinx.cli.required
import org.springframework.stereotype.Component

@Component
class CliParser {
  fun parse(args: Array<String>): Map<String, String>? {
    val parser = ArgParser("access-control-app")

    val login by parser.option(ArgType.String, fullName = "login", shortName = "l", description = "Логин").required()
    val password by parser.option(ArgType.String, fullName = "password", shortName = "p", description = "Пароль").required()
    val action by parser.option(ArgType.String, fullName = "action", shortName = "a", description = "Действие").required()
    val resource by parser.option(ArgType.String, fullName = "resource", shortName = "r", description = "Ресурс").required()
    val volume by parser.option(ArgType.Int, fullName = "volume", shortName = "v", description = "Объём").required()

    return try {
      parser.parse(args)
      mapOf(
        CliArgument.LOGIN.key to login,
        CliArgument.PASSWORD.key to password,
        CliArgument.ACTION.key to action,
        CliArgument.RESOURCE.key to resource,
        CliArgument.VOLUME.key to volume.toString()
      )
    } catch (e: Exception) {
      null
    }
  }
}
