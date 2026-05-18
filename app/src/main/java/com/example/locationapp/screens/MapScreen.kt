package com.example.locationapp.screens

import android.content.Context
import android.content.pm.PackageManager
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContract
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.core.content.ContextCompat
import com.example.locationapp.viewmodels.MapViewModel
import com.google.android.gms.location.LocationServices
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.MapType
import com.google.maps.android.compose.MapUiSettings
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.rememberCameraPositionState
import com.google.maps.android.compose.rememberMarkerState
import timber.log.Timber

@Composable
fun MapScreen(context: Context,mapViewModel: MapViewModel){
//    val posicionInicial= rememberSaveable{LatLng(-18.009640449318805, -70.24189273294334)}

//    val markerState= rememberMarkerState(position=posicionInicial)

    val cameraPositionState= rememberCameraPositionState() //{ position= CameraPosition.fromLatLngZoom(posicionInicial,12f) }

    val properties by remember{ mutableStateOf(MapProperties(mapType = MapType.SATELLITE)) }

    val uiSettings by remember{ mutableStateOf(MapUiSettings(zoomControlsEnabled=false)) }


    val userLocation by mapViewModel.userLocation
    val fusedLocationClient=remember { LocationServices.getFusedLocationProviderClient(context) }
    val permissionLauncher= rememberLauncherForActivityResult(contract= ActivityResultContracts.RequestPermission()) {
        isGranted ->
        if (isGranted){
            mapViewModel.fetchUserLocation(context,fusedLocationClient)
        }
        else{
            Timber.e("el ususario denego el permiso")
        }
    }

    LaunchedEffect(Unit) {
        when(PackageManager.PERMISSION_GRANTED){
            ContextCompat.checkSelfPermission(context,android.Manifest.permission.ACCESS_FINE_LOCATION)->{
                mapViewModel.fetchUserLocation(context,fusedLocationClient)
            }
            else->{
                permissionLauncher.launch(android.Manifest.permission.ACCESS_FINE_LOCATION)
            }
        }
    }

    GoogleMap(modifier = Modifier.fillMaxSize(),
        cameraPositionState=cameraPositionState,
        properties=properties,
        uiSettings=uiSettings,
        onMapLongClick={it->
            println("Se realixzo u longclick em : $it")
        }

    )

    {
        userLocation?.let{it->
            Marker(
                state = rememberMarkerState(position=it),
                title = "Tu Ubicación",
                snippet = "Aqui te encuentras actualmente"

            )
            cameraPositionState.position= CameraPosition.fromLatLngZoom(it,14f)
        }
    }
}