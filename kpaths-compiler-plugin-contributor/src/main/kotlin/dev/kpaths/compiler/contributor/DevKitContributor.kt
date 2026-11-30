package dev.kpaths.compiler.contributor

import org.jetbrains.kotlin.compiler.plugin.AbstractCliOption
import org.jetbrains.kotlin.compiler.plugin.CliOption
import org.jetbrains.kotlin.compiler.plugin.devkit.DevKitCLP
import org.jetbrains.kotlin.config.CompilerConfiguration

class DevKitContributorProcessor : DevKitCLP {
  override val pluginOptions: Collection<CliOption> = emptyList()
  override fun processOption(option: AbstractCliOption, value: String, configuration: CompilerConfiguration) = Unit
}
