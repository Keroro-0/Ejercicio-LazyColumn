package com.example.ejerciciolazycolum.componentes

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.ejerciciolazycolum.componentes.album.Album
import com.example.ejerciciolazycolum.componentes.album.AlbumCard
import com.example.ejerciciolazycolum.componentes.cancion.Cancion

@Composable
fun Cuerpo(modifier: Modifier) {
    val albumes = listOf(
        Album(
            titulo = "Rock Español",
            descripcion = "Clásicos del rock nacional",
            canciones = listOf(
                Cancion("Entre dos tierras", "Héroes del Silencio", Icons.Default.PlayArrow),
                Cancion("Salta", "Tequila", Icons.Default.PlayArrow),
                Cancion("Chiquilla", "Seguridad Social", Icons.Default.PlayArrow)
            )
        ),
        Album(
            titulo = "Pop Español",
            descripcion = "Éxitos modernos y clásicos",
            canciones = listOf(
                Cancion("La Flaca", "Jarabe de Palo", Icons.Default.PlayArrow),
                Cancion("Corazón Partío", "Alejandro Sanz", Icons.Default.PlayArrow),
                Cancion("Me Gustas Tú", "Manu Chao", Icons.Default.PlayArrow)
            )
        ),
        Album(
            titulo = "Flamenco y Fusión",
            descripcion = "Grandes voces y guitarras",
            canciones = listOf(
                Cancion("Volando Voy", "Camarón de la Isla", Icons.Default.PlayArrow),
                Cancion("Mediterráneo", "Joan Manuel Serrat", Icons.Default.PlayArrow),
                Cancion("Sevilla", "Miguel Bosé", Icons.Default.PlayArrow)
            )
        )
    )

    LazyColumn {
        items(albumes) { album ->
            AlbumCard(album)
        }
    }
}

