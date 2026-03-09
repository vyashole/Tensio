package tech.vyas.tensio.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import tech.vyas.tensio.R
import tech.vyas.tensio.presentation.ui.ThemedPreviews
import tech.vyas.tensio.presentation.ui.theme.TensioTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TensioTopAppBar(onAddClick: () -> Unit) {
    TopAppBar(
        title = { Text(stringResource(R.string.app_name)) },
        actions = {
            IconButton(onClick = onAddClick) {
                Icon(Icons.Default.Add, contentDescription = stringResource(R.string.cd_add_record))
            }
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@ThemedPreviews
@Composable
private fun TensioTopAppBarPreview() = TensioTheme {
    TensioTopAppBar(onAddClick = {})
}
