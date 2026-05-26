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
 * Pantalla de perfil o resumen del usuario.
 */
@Composable
fun ProfileScreen(
    navController: NavHostController,
    viewModel: FindUamViewModel
) {
    val total = viewModel.objetos.size
    val perdidos = viewModel.objetos.count { it.estado.name == "PERDIDO" }
    val encontrados = viewModel.objetos.count { it.estado.name == "ENCONTRADO" }
    val recuperados = viewModel.objetos.count { it.estado.name == "RECUPERADO" }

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
                text = "Perfil",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0066CC)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            elevation = CardDefaults.cardElevation(6.dp)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "Usuario UAM",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )

                Text("Correo: estudiante@uam.edu.ni")

                Spacer(modifier = Modifier.height(16.dp))

                Text("Total de publicaciones: $total")
                Text("Objetos perdidos: $perdidos")
                Text("Objetos encontrados: $encontrados")
                Text("Objetos recuperados: $recuperados")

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
