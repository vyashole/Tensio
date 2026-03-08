package tech.vyas.tensio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import dagger.hilt.android.AndroidEntryPoint
import tech.vyas.tensio.presentation.navigation.AppNavigation
import tech.vyas.tensio.presentation.ui.theme.TensioTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TensioTheme {
                AppNavigation()
            }
        }
    }
}
