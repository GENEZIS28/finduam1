package ni.edu.uam.finduam.screens



import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import ni.edu.uam.finduam.model.EstadoObjeto
import ni.edu.uam.finduam.model.Objeto
import ni.edu.uam.finduam.viewmodel.FindUamViewModel

/**
 * Pantalla principal de FindUAM.
 * Muestra los objetos publicados y permite navegar a publicar, perfil o detalle.
 */
@Composable
fun HomeScreen(
    navController: NavHostController,
    viewModel: FindUamViewModel
) {
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate("publish") },
                containerColor = Color(0xFF0066CC)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Publicar objeto", tint = Color.White)
            }
        }
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            text = "FindUAM",
                            fontSize = 30.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF0066CC)
                        )

                        Text(
                            text = "Objetos perdidos y encontrados",
                            fontSize = 14.sp,
                            color = Color.DarkGray
                        )
                    }

                    IconButton(onClick = { navController.navigate("profile") }) {
                        Icon(Icons.Default.Person, contentDescription = "Perfil")
                    }
                }
            }

            item {
                Text(
                    text = "Publicaciones recientes",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            items(viewModel.objetos) { objeto ->
                ObjetoCard(
                    objeto = objeto,
                    onClick = {
                        navController.navigate("detail/${objeto.id}")
                    }
                )
            }
        }
    }
}

/**
 * Tarjeta reutilizable para mostrar un objeto.
 */
@Composable
fun ObjetoCard(
    objeto: Objeto,
    onClick: () -> Unit
) {
    val colorEstado = when (objeto.estado) {
        EstadoObjeto.PERDIDO -> Color(0xFFE53935)
        EstadoObjeto.ENCONTRADO -> Color(0xFF0066CC)
        EstadoObjeto.RECUPERADO -> Color(0xFF2E7D32)
    }

    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        elevation = CardDefaults.cardElevation(5.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = objeto.titulo,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = objeto.categoria,
                fontSize = 14.sp,
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = objeto.ubicacion,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            AssistChip(
                onClick = {},
                label = { Text(objeto.estado.name) },
                colors = AssistChipDefaults.assistChipColors(
                    containerColor = colorEstado.copy(alpha = 0.15f),
                    labelColor = colorEstado
                )
            )
        }
    }
}