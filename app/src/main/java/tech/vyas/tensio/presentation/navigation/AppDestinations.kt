package tech.vyas.tensio.presentation.navigation

import androidx.annotation.StringRes
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed class TensioDestination(
    @StringRes val title: Int,
    val icon: ImageVector,
)
@Serializable data object Dashboard : NavKey
@Serializable data object Records : NavKey
@Serializable data object Statistics : NavKey
