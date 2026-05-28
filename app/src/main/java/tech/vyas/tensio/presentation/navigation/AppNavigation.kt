package tech.vyas.tensio.presentation.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.scene.DialogSceneStrategy
import androidx.navigation3.ui.NavDisplay
import kotlinx.coroutines.launch
import tech.vyas.tensio.presentation.screen.addrecord.AddRecordDialog
import tech.vyas.tensio.presentation.screen.dashboard.DashboardScreen
import tech.vyas.tensio.presentation.screen.records.RecordsScreen
import tech.vyas.tensio.presentation.screen.statistics.StatisticsScreen

@Composable
fun AppNavigation() {
    val backStack = rememberNavBackStack(Dashboard)
    val currentDestination = backStack.lastOrNull()
    val dialogStrategy = remember { DialogSceneStrategy<NavKey>() }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            TensioTopAppBar(onAddClick = {
                backStack.add(AddRecord)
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
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { innerPadding ->
        NavDisplay(
            backStack = backStack,
            modifier = Modifier.padding(innerPadding),
            onBack = { backStack.removeLastOrNull() },
            sceneStrategy = dialogStrategy,
            entryProvider = entryProvider {
                entry<Dashboard> { DashboardScreen() }
                entry<Records> { RecordsScreen() }
                entry<Statistics> { StatisticsScreen() }
                entry<AddRecord>(
                    metadata = DialogSceneStrategy.dialog()
                ) {
                    AddRecordDialog(
                        onSaved = {
                            backStack.removeLastOrNull()
                            scope.launch {
                                snackbarHostState.showSnackbar("Record saved")
                            }
                        },
                        onDismiss = { backStack.removeLastOrNull() }
                    )
                }
            }
        )
    }
}
