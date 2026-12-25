package ru.studmarket.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.ui.Modifier
import ru.studmarket.app.navigation.AppNavGraph
import ru.studmarket.app.ui.theme.Bg
import ru.studmarket.app.ui.theme.StudMarketTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StudMarketTheme {
                Box(Modifier.fillMaxSize().background(Bg).systemBarsPadding()) {
                    AppNavGraph()
                }
            }
        }
    }
}
