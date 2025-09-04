package data

import com.example.applistacomida.R
import model.Platillo


class DataSource {

    fun loadPlatillos(): List<Platillo> {
        return listOf(
        Platillo(R.string.desayuno, R.drawable.desayuno,"$150","Jugo y fruta gratis"),
        Platillo(R.string.hamburger, R.drawable.hamburger, "$100","15% OFF"),
        Platillo(R.string.pizza, R.drawable.pizza, "$200", "Combo Familiar"),
        Platillo(R.string.postre, R.drawable.postre, "$100", "Café gratis"),
        Platillo(R.string.pozole, R.drawable.pozole, "$150", "Oferta Mexicana"),
        Platillo(R.string.tacos, R.drawable.tacos, "$25 c/u", "4 x $80")
        )
    }
}