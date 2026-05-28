package tech.vyas.tensio.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.AreaChart
import androidx.compose.material.icons.filled.TableRows
import androidx.compose.material.icons.outlined.Analytics
import androidx.compose.material.icons.outlined.AreaChart
import androidx.compose.material.icons.outlined.TableRows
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
    Dashboard -> Icons.Outlined.AreaChart
    Records -> Icons.Outlined.TableRows
    Statistics -> Icons.Outlined.Analytics
    else -> Icons.Outlined.Analytics
}

private fun getSelectedIcon(dest: NavKey): ImageVector = when (dest) {
    Dashboard -> Icons.Filled.AreaChart
    Records -> Icons.Filled.TableRows
    Statistics -> Icons.Filled.Analytics
    else -> Icons.Filled.Analytics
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
