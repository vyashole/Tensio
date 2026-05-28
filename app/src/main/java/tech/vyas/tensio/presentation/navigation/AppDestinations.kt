package tech.vyas.tensio.presentation.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable data object Dashboard : NavKey
@Serializable data object Records : NavKey
@Serializable data object Statistics : NavKey
@Serializable
data object AddRecord : NavKey
