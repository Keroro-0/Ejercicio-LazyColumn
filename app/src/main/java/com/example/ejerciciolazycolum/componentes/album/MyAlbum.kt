package com.example.ejerciciolazycolum.componentes.album

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import com.example.ejerciciolazycolum.componentes.cancion.MyCancion

@Composable
fun AlbumCard(album: Album) {
    val context = LocalContext.current

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(235, 255, 250)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            // Título del álbum
            Text(
                text = album.titulo,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold
                )
            )

            // Descripción
            Text(
                text = album.descripcion,
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = Color(0xFF5D4037)
                )
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Canciones en LazyRow
            LazyRow {
                items(album.canciones) { cancion ->
                    MyCancion(
                        modifier = Modifier
                            .padding(6.dp)
                            .clickable {
                                Toast.makeText(
                                    context,
                                    "Reproduciendo: ${cancion.titulo}",
                                    Toast.LENGTH_SHORT
                                ).show()
                            },
                        cancion = cancion
                    )
                }
            }
        }
    }
}
