package com.example.locationapp.viewmodels

import android.content.Context
import android.content.pm.PackageManager
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModel
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.maps.model.LatLng
import timber.log.Timber

class MapViewModel: ViewModel() {
    private val _userLocation=mutableStateOf<LatLng?>(null)
    val userLocation: State<LatLng?> = _userLocation

    fun fetchUserLocation(context: Context, fusedLocationProviderClient: FusedLocationProviderClient){
        if(ContextCompat.checkSelfPermission(context,android.Manifest.permission.ACCESS_FINE_LOCATION)==PackageManager.PERMISSION_GRANTED){
            try {
                fusedLocationProviderClient.lastLocation.addOnSuccessListener { location->
                    location?.let{
                        it->
                        val userLatLng= LatLng(it.latitude,it.longitude)
                        _userLocation.value=userLatLng
                    }
                }
            }catch (e: SecurityException){
                Timber.e("Se revocó el permiso de acceso a la ubicación: ${e.localizedMessage}")
            }
        }
        else{
            Timber.e("No se concedió el permiso de ubicación")
        }
    }
}