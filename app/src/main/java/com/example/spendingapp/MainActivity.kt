package com.example.spendingapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.spendingapp.navigation.AppNavigation // DÒNG QUAN TRỌNG: Chỉ đường đến file Navigation
import com.example.spendingapp.ui.theme.SpendingAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            SpendingAppTheme {
                // Surface là lớp nền của ứng dụng
                Surface(modifier = Modifier.fillMaxSize()) {
                    AppNavigation() // AppNavigation phải nằm TRONG dấu ngoặc của Surface
                }
            }
        }
    }
}
