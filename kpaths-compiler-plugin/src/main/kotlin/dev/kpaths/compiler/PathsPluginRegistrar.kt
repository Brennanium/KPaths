package dev.kpaths.compiler

import org.jetbrains.kotlin.backend.common.extensions.IrGenerationExtension
import org.jetbrains.kotlin.compiler.plugin.CompilerPluginRegistrar
import org.jetbrains.kotlin.compiler.plugin.devkit.DevKitComponentRegistrar
import org.jetbrains.kotlin.config.CompilerConfiguration
import org.jetbrains.kotlin.fir.extensions.FirExtensionRegistrarAdapter

/** Registers the FIR declaration and IR-body halves of the experimental `Paths` generator. */
public class PathsPluginRegistrar : DevKitComponentRegistrar {
  override fun CompilerPluginRegistrar.ExtensionStorage.registerExtensions(configuration: CompilerConfiguration) {
    val adapterBridge = KPathsAdapterBridge()
    val firSnapshot = configuration.get(KPathsCompilerConfiguration.firSnapshotPath)?.let(::PathsFirSnapshot)
    FirExtensionRegistrarAdapter.registerExtension(PathsFirRegistrar(adapterBridge, firSnapshot))
    IrGenerationExtension.registerExtension(
      PathsIrGenerationExtension(configuration.get(KPathsCompilerConfiguration.irSnapshotPath), adapterBridge),
    )
  }

}
