package com.example.listacomida.ui.view

import androidx.compose.foundation.Image

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.listacomida.model.Platillo
import androidx.compose.ui.graphics.Color

@Composable
fun MenuCard(
    platillo: Platillo,
    modifier: Modifier = Modifier
) {
    Card(modifier) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Imagen circular
            Image(
                painter = painterResource(platillo.drawableResourceId),
                contentDescription = stringResource(platillo.stringResourceId),
                modifier = Modifier
                    .size(90.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )

            // Texto del platillo
            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = stringResource(platillo.stringResourceId),
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "Precio: ${platillo.precio}",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = platillo.oferta,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Red
                )
            }
        }
    }
}