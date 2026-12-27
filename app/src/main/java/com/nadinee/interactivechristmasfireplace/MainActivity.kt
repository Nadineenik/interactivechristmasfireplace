package com.nadinee.interactivechristmasfireplace

import android.os.Bundle
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nadinee.interactivechristmasfireplace.data.SettingsRepository
import com.nadinee.interactivechristmasfireplace.data.fireplaceDataStore
import com.nadinee.interactivechristmasfireplace.presentation.fireplace.FireplaceScreen
import com.nadinee.interactivechristmasfireplace.presentation.fireplace.FireplaceViewModel
import com.nadinee.interactivechristmasfireplace.ui.theme.InteractiveChristmasFireplaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Keep screen awake so the fireplace can run as a cozy screensaver
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)

        val repository = SettingsRepository(applicationContext.fireplaceDataStore)

        setContent {
            InteractiveChristmasFireplaceTheme {
                val viewModel: FireplaceViewModel = viewModel(
                    factory = FireplaceViewModel.factory(repository)
                )
                FireplaceScreen(viewModel = viewModel)
            }
        }
    }
}
