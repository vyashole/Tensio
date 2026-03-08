package tech.vyas.tensio.presentation.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import tech.vyas.tensio.domain.model.BpEntry
import tech.vyas.tensio.presentation.BpEntryViewModel
import tech.vyas.tensio.presentation.screen.dashboard.DashboardScreen
import tech.vyas.tensio.presentation.screen.records.RecordsScreen
import tech.vyas.tensio.presentation.screen.statistics.StatisticsScreen
import java.time.LocalDateTime

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation() {
    val backStack = rememberNavBackStack(Dashboard)
    val currentDestination = backStack.lastOrNull()

    val viewModel: BpEntryViewModel = hiltViewModel()

    val tabs = listOf(
        Triple(Dashboard, "Dashboard", Icons.Default.FavoriteBorder),
        Triple(Records, "Records", Icons.AutoMirrored.Filled.List),
        Triple(Statistics, "Statistics", Icons.Default.BarChart),
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tensio") },
                actions = {
                    IconButton(onClick = {
                        viewModel.addEntry(
                            BpEntry(
                                measuredAt = LocalDateTime.now(),
                                systolic = 120,
                                diastolic = 80,
                                pulse = 72
                            )
                        )
                    }) {
                        Icon(Icons.Default.Add, contentDescription = "Add Record")
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                tabs.forEach { (dest, label, icon) ->
                    NavigationBarItem(
                        selected = currentDestination?.let { it::class == dest::class } ?: false,
                        onClick = {
                            backStack.clear()
                            backStack.add(dest)
                        },
                        icon = { Icon(icon, contentDescription = label) },
                        label = { Text(label) }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavDisplay(
            backStack = backStack,
            modifier = Modifier.padding(innerPadding),
            onBack = { backStack.removeLastOrNull() },
            entryProvider = entryProvider {
                entry<Dashboard> { DashboardScreen() }
                entry<Records> { RecordsScreen() }
                entry<Statistics> { StatisticsScreen() }
            }
        )
    }
}
