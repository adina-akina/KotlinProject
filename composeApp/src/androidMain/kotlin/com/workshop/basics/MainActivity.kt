package com.workshop.basics

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview


var appActivity: ComponentActivity? = null

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        appActivity = this

        setContent {
            App()
        }


    }
    override fun onDestroy() {
        super.onDestroy()
        if (appActivity == this) {
            appActivity = null
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    App()
}

