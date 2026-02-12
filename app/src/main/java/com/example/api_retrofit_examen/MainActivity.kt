package com.example.api_retrofit_examen

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.api_retrofit_examen.ui.screens.CharactersListScreen
import com.example.api_retrofit_examen.ui.theme.APIRetrofitExamenTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            APIRetrofitExamenTheme {
                CharactersListScreen()
            }
        }
    }
}