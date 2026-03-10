package tech.vyas.tensio.presentation.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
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

@Composable
fun AppNavigation() {
    val backStack = rememberNavBackStack(Dashboard)
    val currentDestination = backStack.lastOrNull()

    val viewModel: BpEntryViewModel = hiltViewModel()

    Scaffold(
        topBar = {
            TensioTopAppBar(onAddClick = {
                viewModel.addEntry(
                    BpEntry(
                        measuredAt = LocalDateTime.now(),
                        systolic = 120,
                        diastolic = 80,
                        pulse = 72
                    )
                )
            })
        },
        bottomBar = {
            TensioBottomBar(
                tabs = listOf(Dashboard, Records, Statistics),
                currentDestination = currentDestination,
                onTabSelected = { dest ->
                    backStack.clear()
                    backStack.add(dest)
                }
            )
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
