package com.ucb.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.google.firebase.FirebaseApp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        // 🔥 Inicializar Firebase
        FirebaseApp.initializeApp(this)

        // 🔥 Remote Config
        val remoteConfig = RemoteConfigService()
        remoteConfig.init()

        remoteConfig.fetchAndActivate {
            val mensaje = remoteConfig.getString("mensaje_app")
            println("REMOTE CONFIG: $mensaje")
        }

        setContent {
            App()
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    App()
}