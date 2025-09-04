package tech.joseph.app

import android.Manifest
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val requestPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { perms ->
            // handle permission results if required
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestPermissionLauncher.launch(arrayOf(Manifest.permission.RECORD_AUDIO))

        setContent {
            MaterialTheme {
                Surface(modifier = Modifier) {
                    val vm = androidx.lifecycle.viewmodel.compose.viewModel<MainViewModel>()
                    tech.joseph.app.ui.JosephApp(viewModel = vm)
                }
            }
        }
    }
}
