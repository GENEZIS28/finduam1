package ni.edu.uam.finduam.viewmodel


import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import ni.edu.uam.finduam.R
import ni.edu.uam.finduam.model.EstadoObjeto
import ni.edu.uam.finduam.model.Objeto

class FindUamViewModel : ViewModel() {

    val objetos = mutableStateListOf(
        Objeto(
            id = 1,
            titulo = "Cargador de laptop",
            descripcion = "Cargador negro encontrado cerca de la biblioteca.",
            categoria = "Electrónicos",
            ubicacion = "Biblioteca UAM",
            fecha = "20/05/2026",
            estado = EstadoObjeto.ENCONTRADO,
            imagen = R.drawable.objeto_1
        ),
        Objeto(
            id = 2,
            titulo = "Llaves con llavero rojo",
            descripcion = "Se perdieron unas llaves con un llavero rojo.",
            categoria = "Llaves",
            ubicacion = "Cafetería",
            fecha = "19/05/2026",
            estado = EstadoObjeto.PERDIDO,
            imagen = R.drawable.objeto_2
        )
    )

    fun agregarObjeto(
        titulo: String,
        descripcion: String,
        categoria: String,
        ubicacion: String,
        fecha: String,
        estado: EstadoObjeto,
        imagen: Int
    ) {
        objetos.add(
            Objeto(
                id = objetos.size + 1,
                titulo = titulo,
                descripcion = descripcion,
                categoria = categoria,
                ubicacion = ubicacion,
                fecha = fecha,
                estado = estado,
                imagen = imagen
            )
        )
    }

    fun obtenerObjetoPorId(id: Int): Objeto? {
        return objetos.find { it.id == id }
    }
}