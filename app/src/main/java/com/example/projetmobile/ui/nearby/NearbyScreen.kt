package com.example.projetmobile.ui.nearby

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOff
import androidx.compose.material.icons.filled.LocationSearching
import androidx.compose.material.icons.filled.NearMe
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun NearbyScreen(
    innerPadding: PaddingValues,
    onStationClick: (Long) -> Unit,
    viewModel: NearbyViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val nearbyStations by viewModel.nearbyStations.collectAsStateWithLifecycle()
    val userLocation by viewModel.userLocation.collectAsStateWithLifecycle()
    val isLocating by viewModel.isLocating.collectAsStateWithLifecycle()
    val radiusMeters by viewModel.radiusMeters.collectAsStateWithLifecycle()

    var hasPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED
        )
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        hasPermission = granted
        if (granted) viewModel.fetchLocation()
    }

    LaunchedEffect(hasPermission) {
        if (hasPermission) viewModel.fetchLocation()
    }

    when {
        !hasPermission -> {
            CenteredMessage(
                icon = { Icon(Icons.Filled.LocationOff, null, modifier = Modifier.size(64.dp)) },
                title = "Localisation requise",
                subtitle = "Pour afficher les stations à proximité"
            ) {
                Button(onClick = {
                    permissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
                }) {
                    Text("Autoriser la localisation")
                }
            }
        }

        isLocating -> {
            Box(
                modifier = Modifier.fillMaxSize().padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CircularProgressIndicator()
                    Spacer(Modifier.height(12.dp))
                    Text("Localisation en cours…", style = MaterialTheme.typography.bodyMedium)
                }
            }
        }

        userLocation == null -> {
            CenteredMessage(
                icon = { Icon(Icons.Filled.LocationSearching, null, modifier = Modifier.size(64.dp)) },
                title = "Position introuvable",
                subtitle = "GPS indisponible. Sur émulateur : ouvrir « ... » → Location → entrer 48.8566 / 2.3522 → Set Location"
            ) {
                Button(onClick = { viewModel.fetchLocation() }) {
                    Text("Réessayer")
                }
            }
        }

        nearbyStations.isEmpty() -> {
            CenteredMessage(
                icon = { Icon(Icons.Filled.NearMe, null, modifier = Modifier.size(64.dp)) },
                title = "Aucune station à ${radiusMeters} m",
                subtitle = "Modifiez le rayon dans les Réglages"
            )
        }

        else -> {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(innerPadding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    Text(
                        text = "${nearbyStations.size} station(s) dans un rayon de ${radiusMeters} m",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                }
                items(nearbyStations, key = { it.station.stationId }) { nearby ->
                    NearbyStationCard(
                        nearby = nearby,
                        onClick = { onStationClick(nearby.station.stationId) }
                    )
                }
            }
        }
    }
}

@Composable
private fun NearbyStationCard(
    nearby: NearbyViewModel.NearbyStation,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val station = nearby.station
    Card(onClick = onClick, modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = station.name,
                    style = MaterialTheme.typography.titleSmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Méca ${station.mechanicalBikes}  Élec ${station.electricBikes}  Libres ${station.numDocksAvailable}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text(
                text = formatDistance(nearby.distanceMeters),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(start = 12.dp)
            )
        }
    }
}

private fun formatDistance(meters: Float): String =
    if (meters < 1000) "${meters.toInt()} m" else "${"%.1f".format(meters / 1000)} km"

@Composable
private fun CenteredMessage(
    icon: @Composable () -> Unit,
    title: String,
    subtitle: String,
    action: (@Composable () -> Unit)? = null
) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(32.dp)
        ) {
            icon()
            Spacer(Modifier.height(16.dp))
            Text(title, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(4.dp))
            Text(
                subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            if (action != null) {
                Spacer(Modifier.height(16.dp))
                action()
            }
        }
    }
}
