package ni.edu.uam.finduam.model


enum class EstadoObjeto {
    PERDIDO,
    ENCONTRADO,
    RECUPERADO
}

data class Objeto(
    val id: Int,
    val titulo: String,
    val descripcion: String,
    val categoria: String,
    val ubicacion: String,
    val fecha: String,
    val estado: EstadoObjeto,
    val imagen: Int // Imagen del objeto desde drawable
)