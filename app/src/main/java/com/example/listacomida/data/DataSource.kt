package com.example.listacomida.data

import com.example.listacomida.R
import com.example.listacomida.model.Platillo

class DataSource  {

    fun loadPlatillos(): List<Platillo>{
        return listOf<Platillo>(
            Platillo(R.string.hamburguer, R.drawable.hamburger, "$85", "Incluye papas"),
            Platillo(R.string.postre, R.drawable.postre, "$45", "2x1 en domingo"),
            Platillo(R.string.pozole, R.drawable.pozole, "$80", "15% descuento"),
            Platillo(R.string.pizza, R.drawable.pizza, "$120", "Refresco gratis"),
            Platillo(R.string.desayuno, R.drawable.desayuno, "$65", "Café o jugo incluido"),
            Platillo(R.string.tacos, R.drawable.tacos, "$50", "Martes 2x1")

        )
    }
}