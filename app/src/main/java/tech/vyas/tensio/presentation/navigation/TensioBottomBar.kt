package tech.vyas.tensio.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.FavoriteBorder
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
fun TensioBottomBar(
    tabs: List<Triple<NavKey, String, ImageVector>>,
    currentDestination: NavKey?,
    onTabSelected: (NavKey) -> Unit,
) {
    NavigationBar {
        tabs.forEach { (dest, label, icon) ->
            NavigationBarItem(
                selected = currentDestination == dest,
                onClick = { onTabSelected(dest) },
                icon = { Icon(icon, contentDescription = label) },
                label = { Text(label) }
            )
        }
    }
}

@ThemedPreviews
@Composable
private fun TensioBottomBarPreview() = TensioTheme {
    val previewTabs = listOf(
        Triple(Dashboard, stringResource(R.string.tab_dashboard), Icons.Default.FavoriteBorder),
        Triple(Records, stringResource(R.string.tab_records), Icons.AutoMirrored.Filled.List),
        Triple(Statistics, stringResource(R.string.tab_statistics), Icons.Default.BarChart),
    )
    TensioBottomBar(
        tabs = previewTabs,
        currentDestination = Dashboard,
        onTabSelected = {}
    )
}
