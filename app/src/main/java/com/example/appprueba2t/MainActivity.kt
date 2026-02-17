package com.example.appprueba2t

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Surface
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.appprueba2t.ui.theme.AppPrueba2TTheme
import com.example.appprueba2t.ui.theme.screens.ProductosScr
import com.example.appprueba2t.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppPrueba2TTheme {
                Surface() {
                    val vm: MainViewModel = viewModel()
                    ProductosScr(vm)
                }
            }
        }
    }
}
