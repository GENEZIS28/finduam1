package ni.edu.uam.finduam.screens



import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import ni.edu.uam.finduam.R
import ni.edu.uam.finduam.model.EstadoObjeto
import ni.edu.uam.finduam.viewmodel.FindUamViewModel

@Composable
fun PublishScreen(
    navController: NavHostController,
    viewModel: FindUamViewModel
) {
    var titulo by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var categoria by remember { mutableStateOf("") }
    var ubicacion by remember { mutableStateOf("") }
    var fecha by remember { mutableStateOf("") }
    var estado by remember { mutableStateOf(EstadoObjeto.PERDIDO) }
    var imagenSeleccionada by remember { mutableStateOf(R.drawable.objeto_1) }

    var expandedEstado by remember { mutableStateOf(false) }
    var expandedImagen by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf("") }

    val celeste = Color(0xFF03A9F4)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
            }

            Text(
                text = "Publicar objeto",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = celeste
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Image(
            painter = painterResource(id = imagenSeleccionada),
            contentDescription = "Imagen seleccionada",
            modifier = Modifier
                .fillMaxWidth()
                .height(160.dp)
                .clip(RoundedCornerShape(18.dp)),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = { expandedImagen = true },
            colors = ButtonDefaults.buttonColors(containerColor = celeste)
        ) {
            Text("Seleccionar imagen")
        }

        DropdownMenu(
            expanded = expandedImagen,
            onDismissRequest = { expandedImagen = false }
        ) {
            DropdownMenuItem(
                text = { Text("Imagen 1") },
                onClick = {
                    imagenSeleccionada = R.drawable.objeto_1
                    expandedImagen = false
                }
            )
            DropdownMenuItem(
                text = { Text("Imagen 2") },
                onClick = {
                    imagenSeleccionada = R.drawable.objeto_2
                    expandedImagen = false
                }
            )
            DropdownMenuItem(
                text = { Text("Imagen 3") },
                onClick = {
                    imagenSeleccionada = R.drawable.objeto_3
                    expandedImagen = false
                }
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = titulo,
            onValueChange = {
                titulo = it
                error = ""
            },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Título") },
            placeholder = { Text("Ej: Cargador de laptop") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = descripcion,
            onValueChange = { descripcion = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Descripción") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = categoria,
            onValueChange = { categoria = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Categoría") },
            placeholder = { Text("Ej: Electrónicos") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = ubicacion,
            onValueChange = { ubicacion = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Ubicación") },
            placeholder = { Text("Ej: Biblioteca") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = fecha,
            onValueChange = { fecha = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Fecha") },
            placeholder = { Text("Ej: 20/05/2026") }
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text("Estado del objeto", fontWeight = FontWeight.Bold)

        Box {
            Button(
                onClick = { expandedEstado = true },
                colors = ButtonDefaults.buttonColors(containerColor = celeste)
            ) {
                Text(estado.name)
            }

            DropdownMenu(
                expanded = expandedEstado,
                onDismissRequest = { expandedEstado = false }
            ) {
                EstadoObjeto.values().forEach { item ->
                    DropdownMenuItem(
                        text = { Text(item.name) },
                        onClick = {
                            estado = item
                            expandedEstado = false
                        }
                    )
                }
            }
        }

        if (error.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(error, color = Color.Red)
        }

        Spacer(modifier = Modifier.height(18.dp))

        Button(
            onClick = {
                if (titulo.isBlank()) {
                    error = "Debes escribir un título."
                } else if (categoria.isBlank()) {
                    error = "Debes escribir una categoría."
                } else {
                    viewModel.agregarObjeto(
                        titulo = titulo,
                        descripcion = descripcion,
                        categoria = categoria,
                        ubicacion = ubicacion,
                        fecha = fecha,
                        estado = estado,
                        imagen = imagenSeleccionada
                    )
                    navController.navigate("home")
                }
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = celeste)
        ) {
            Text("Guardar publicación")
        }
    }
}