package com.example.siarsip

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import com.example.siarsip.navigation.NavGraph
import com.example.siarsip.ui.theme.SiArsipTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SiArsipApp()
        }
    }
}

@Composable
fun SiArsipApp() {
    SiArsipTheme {
        val navController = rememberNavController()
        Surface(
            color = MaterialTheme.colorScheme.background
        ) {
            NavGraph(navController = navController)
        }
    }
}
