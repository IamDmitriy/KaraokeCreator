package com.example.updaterandroidapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import com.easyapps.updaterModule.UpdaterModuleApp

class MainActivity : ComponentActivity() {

    private val repo = UpdaterModuleApp.getUpdaterRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Button(
                onClick = { repo.updateAsync() }
            ) {
                Text("хуяк")
            }
        }
    }
}

