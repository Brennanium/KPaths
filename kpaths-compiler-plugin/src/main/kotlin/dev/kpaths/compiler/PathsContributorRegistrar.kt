package dev.kpaths.compiler

import org.jetbrains.kotlin.backend.common.extensions.IrGenerationExtension
import org.jetbrains.kotlin.compiler.plugin.CompilerPluginRegistrar
import org.jetbrains.kotlin.config.CompilerConfiguration
import org.jetbrains.kotlin.fir.FirSession
import org.jetbrains.kotlin.fir.extensions.FirExtensionRegistrar
import org.jetbrains.kotlin.fir.extensions.FirExtensionRegistrarAdapter

/**
 * Installs KPaths generation for a cooperating plugin's explicit catalog requests.
 *
 * The caller owns the generated declarations and must forward their FIR callbacks to
 * [KPathsGenerationRegistry]. This registrar does not discover `@Pathable` declarations, so it
 * can coexist with the ordinary KPaths plugin in a separate classloader.
 */
@ExperimentalKPathsCompilerApi
@OptIn(ExperimentalKPathsCompilerApi::class)
public class PathsContributorRegistrar : CompilerPluginRegistrar() {
  override val pluginId: String = "dev.kpaths.compiler.contributor-support"
  override val supportsK2: Boolean = true

  override fun ExtensionStorage.registerExtensions(configuration: CompilerConfiguration) {
    val bridge = KPathsAdapterBridge()
    FirExtensionRegistrarAdapter.registerExtension(object : FirExtensionRegistrar() {
      override fun ExtensionRegistrarContext.configurePlugin() {
        +{ session: FirSession -> KPathsGenerationRegistry(session, bridge) }
        +{ session: FirSession -> PathsDiagnosticCheckers(session, requestsOnly = true) }
      }
    })
    IrGenerationExtension.registerExtension(PathsIrGenerationExtension(null, bridge))
  }
}
