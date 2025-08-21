package com.example.recetasapp.ui.screens

import android.content.Intent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.recetas.R
import com.example.recetasapp.data.local.entity.RecetaEntity
import com.example.recetasapp.ui.MainViewModel

@Composable
fun DetailScreen(
    recetaId: Long,
    onBackClick: () -> Unit,
    viewModel: MainViewModel = hiltViewModel()
) {
    LaunchedEffect(recetaId) {
        viewModel.onRecetaSelected(recetaId)
    }

    val receta by viewModel.selectedReceta.collectAsState()

    receta?.let {
        DetailScreenContent(it, onBackClick)
    } ?: run {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
    }
}

@Composable
fun DetailScreenContent(receta: RecetaEntity, onBackClick: () -> Unit) {
    val context = LocalContext.current
    val imageResId = remember(receta.imagen) {
        context.resources.getIdentifier(
            receta.imagen,
            "drawable",
            context.packageName
        )
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(bottom = 16.dp)
    ) {
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
            ) {
                if (imageResId != 0) {
                    Image(
                        painter = painterResource(id = imageResId),
                        contentDescription = receta.nombre,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }
                IconButton(
                    onClick = onBackClick,
                    modifier = Modifier.align(Alignment.TopStart).padding(16.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Volver",
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
        item {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = receta.nombre,
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    IconButton(
                        onClick = {
                            val shareIntent = Intent().apply {
                                setAction(Intent.ACTION_SEND) // Cambiado a setAction()
                                putExtra(Intent.EXTRA_TEXT, "Receta: ${receta.nombre}\n\nIngredientes:\n${receta.ingredientes.joinToString("\n")}\n\nPreparación:\n${receta.preparacion.joinToString("\n")}")
                                setType("text/plain") // Cambiado a setType()
                            }
                            context.startActivity(Intent.createChooser(shareIntent, null))
                        }
                    ) {
                        Icon(imageVector = Icons.Default.Share,
                            contentDescription = "Compartir",
                            tint = MaterialTheme.colorScheme.onSurface
                        )

                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    items(receta.tags) { tag ->
                        AssistChip(onClick = {}, label = { Text(tag) })
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    InfoItem(
                        iconResId = R.drawable.ic_portions,
                        value = "${receta.porciones}",
                        label = "Porciones",
                    )
                    InfoItem(
                        iconResId = R.drawable.ic_time,
                        value = "30 min", // Tiempo de preparación no está en el modelo, se asume.
                        label = "Tiempo"
                    )
                    InfoItem(
                        iconResId = R.drawable.ic_carb,
                        value = "${receta.carbs}g",
                        label = "Carbs"
                    )
                    InfoItem(
                        iconResId = R.drawable.ic_protein,
                        value = "${receta.protein}g",
                        label = "Proteínas"
                    )
                    InfoItem(
                        iconResId = R.drawable.ic_fat,
                        value = "${receta.grasa}g",
                        label = "Grasas"
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Ingredientes",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(8.dp))
                receta.ingredientes.forEachIndexed { index, ingrediente ->
                    Text(
                        text = "• $ingrediente",
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(start = 8.dp),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Preparación",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(8.dp))
                receta.preparacion.forEachIndexed { index, paso ->
                    Text(
                        text = "${index + 1}. $paso",
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(start = 8.dp),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}

@Composable
fun InfoItem(iconResId: Int, value: String, label: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            painter = painterResource(id = iconResId),
            contentDescription = label,
            modifier = Modifier.size(24.dp),
            tint = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = value,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = label,
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurface
            )
    }
}