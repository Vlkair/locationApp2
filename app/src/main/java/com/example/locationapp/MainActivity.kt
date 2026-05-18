package com.example.locationapp

import android.content.Context
import android.os.Bundle
import android.widget.Toast
import android.widget.ZoomControls
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.locationapp.screens.MapScreen
import com.example.locationapp.ui.theme.LocationAppTheme
import com.example.locationapp.viewmodels.MapViewModel
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.MapType
import com.google.maps.android.compose.MapUiSettings
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.rememberCameraPositionState
import com.google.maps.android.compose.rememberMarkerState
import com.google.maps.android.ktx.model.cameraPosition

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//la api se debe colocar en el local.properties
        //API_KEY
        //ASI COMO EN SPRINGBOOT
        //COMO ENCAPSULAR EL API_KEY
//        val context=this.applicationContext


        enableEdgeToEdge()
        setContent {
            LocationAppTheme {
                val context by remember { mutableStateOf(this.applicationContext)}
                val mapViewModel= MapViewModel()
                MapScreen(context, mapViewModel)
            }
        }
    }
}
