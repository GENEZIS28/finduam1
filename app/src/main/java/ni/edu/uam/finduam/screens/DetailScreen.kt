package ni.edu.uam.finduam.screens



import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import ni.edu.uam.finduam.viewmodel.FindUamViewModel

/**
 * Pantalla de detalle.
 * Muestra la información completa de un objeto seleccionado.
 */
@Composable
fun DetailScreen(
    navController: NavHostController,
    viewModel: FindUamViewModel,
    objectId: Int
) {
    val objeto = viewModel.obtenerObjetoPorId(objectId)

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
                text = "Detalle",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0066CC)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (objeto == null) {
            Text("No se encontró el objeto.")
        } else {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                elevation = CardDefaults.cardElevation(6.dp)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        text = objeto.titulo,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text("Descripción: ${objeto.descripcion}")
                    Text("Categoría: ${objeto.categoria}")
                    Text("Ubicación: ${objeto.ubicacion}")
                    Text("Fecha: ${objeto.fecha}")
                    Text("Estado: ${objeto.estado.name}")

                    Spacer(modifier = Modifier.height(20.dp))

                    Button(
                        onClick = { navController.navigate("home") },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0066CC))
                    ) {
                        Text("Volver al inicio")
                    }
                }
            }
        }
    }
}