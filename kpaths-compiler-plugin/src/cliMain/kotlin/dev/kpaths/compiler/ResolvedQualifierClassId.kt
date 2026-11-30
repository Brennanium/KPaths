package dev.kpaths.compiler

import org.jetbrains.kotlin.fir.expressions.FirResolvedQualifier
import org.jetbrains.kotlin.name.ClassId

internal val FirResolvedQualifier.kPathsClassId: ClassId?
  get() = qualifierSymbol?.classId
