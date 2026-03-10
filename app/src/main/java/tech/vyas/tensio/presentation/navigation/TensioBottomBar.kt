package tech.vyas.tensio.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.automirrored.outlined.List
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.QueryStats
import androidx.compose.material.icons.outlined.Dashboard
import androidx.compose.material.icons.outlined.QueryStats
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.navigation3.runtime.NavKey
import tech.vyas.tensio.R
import tech.vyas.tensio.presentation.ui.ThemedPreviews
import tech.vyas.tensio.presentation.ui.theme.TensioTheme

@Composable
private fun getTitle(dest: NavKey): String = when (dest) {
    Dashboard -> stringResource(R.string.tab_dashboard)
    Records -> stringResource(R.string.tab_records)
    Statistics -> stringResource(R.string.tab_statistics)
    else -> ""
}

private fun getIcon(dest: NavKey): ImageVector = when (dest) {
    Dashboard -> Icons.Outlined.Dashboard
    Records -> Icons.AutoMirrored.Outlined.List
    Statistics -> Icons.Outlined.QueryStats
    else -> Icons.Outlined.Dashboard
}

private fun getSelectedIcon(dest: NavKey): ImageVector = when (dest) {
    Dashboard -> Icons.Filled.Dashboard
    Records -> Icons.AutoMirrored.Filled.List
    Statistics -> Icons.Filled.QueryStats
    else -> Icons.Filled.Dashboard
}

@Composable
fun TensioBottomBar(
    tabs: List<NavKey>,
    currentDestination: NavKey?,
    onTabSelected: (NavKey) -> Unit,
) {
    NavigationBar {
        tabs.forEach { dest ->
            val label = getTitle(dest)
            val selected = currentDestination == dest
            NavigationBarItem(
                selected = selected,
                onClick = { onTabSelected(dest) },
                icon = {
                    Icon(
                        if (selected) getSelectedIcon(dest) else getIcon(dest),
                        contentDescription = label
                    )
                },
                label = { Text(label) }
            )
        }
    }
}

@ThemedPreviews
@Composable
private fun TensioBottomBarPreview() = TensioTheme {
    TensioBottomBar(
        tabs = listOf(Dashboard, Records, Statistics),
        currentDestination = Dashboard,
        onTabSelected = {}
    )
}
