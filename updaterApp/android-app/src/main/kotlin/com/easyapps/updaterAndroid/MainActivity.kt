package com.easyapps.updaterAndroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material.Button
import androidx.compose.material.Text

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // val repo = UpdaterModuleApp.getUpdaterRepository()

        setContent {
            Button(
                onClick = {
                    //  repo.updateAsync()
                }
            ) {
                Text(text = "хуяк")
            }
        }
    }
}