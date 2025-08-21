package com.example.recetasapp.data.local.database

import com.example.recetasapp.data.local.dao.RecetaDao
import com.example.recetasapp.data.local.entity.RecetaEntity

suspend fun populateDatabase(recetaDao: RecetaDao) {
    val recetas = listOf(
        RecetaEntity(
            nombre = "Pollo a la Naranja",
            descripcion = "Una deliciosa receta asiática con un toque cítrico.",
            tags = listOf("Pollo", "Asiática", "Cena", "Fácil"),
            porciones = 4,
            carbs = 30.5,
            protein = 25.0,
            grasa = 15.2,
            ingredientes = listOf(
                "1 lb de pechuga de pollo",
                "1/2 taza de jugo de naranja",
                "2 cucharadas de salsa de soya",
                "1 cucharada de jengibre rallado",
                "1 diente de ajo picado"
            ),
            preparacion = listOf(
                "Corta el pollo en cubos y saltea en un sartén.",
                "En un tazón, mezcla el jugo de naranja, salsa de soya, jengibre y ajo.",
                "Vierte la mezcla sobre el pollo y cocina a fuego lento hasta que espese.",
                "Sirve caliente y disfruta."
            ),
            imagen = "receta_1"
        ),
        RecetaEntity(
            nombre = "Pasta Carbonara Cremosa",
            descripcion = "La clásica pasta carbonara, pero con un giro extra cremoso.",
            tags = listOf("Pasta", "Italiana", "Cena"),
            porciones = 2,
            carbs = 55.0,
            protein = 20.0,
            grasa = 35.8,
            ingredientes = listOf(
                "200g de pasta (spaghetti)",
                "100g de panceta o guanciale",
                "2 yemas de huevo",
                "50g de queso Parmigiano Reggiano",
                "Pimienta negra molida"
            ),
            preparacion = listOf(
                "Cuece la pasta según las instrucciones del paquete.",
                "En una sartén, fríe la panceta hasta que esté crujiente.",
                "En un tazón, mezcla las yemas de huevo con el queso y la pimienta.",
                "Escurre la pasta, reservando un poco del agua. Vierte la pasta en la sartén con la panceta. Agrega la mezcla de huevo y queso y un poco de agua de la pasta. Remueve rápidamente hasta que la salsa se vuelva cremosa. ¡No cocines el huevo!",
                "Sirve inmediatamente con más queso y pimienta."
            ),
            imagen = "receta_2"
        ),
        RecetaEntity(
            nombre = "Ensalada de Quinoa",
            descripcion = "Una ensalada refrescante y nutritiva, ideal para un almuerzo ligero.",
            tags = listOf("Ensalada", "Vegetariana", "Almuerzo", "Saludable"),
            porciones = 3,
            carbs = 40.2,
            protein = 10.5,
            grasa = 8.7,
            ingredientes = listOf(
                "1 taza de quinoa cocida",
                "1 pepino picado",
                "1 tomate picado",
                "1/2 cebolla morada picada",
                "Jugo de 1 limón",
                "Cilantro picado",
                "Sal y pimienta al gusto"
            ),
            preparacion = listOf(
                "En un bol grande, combina la quinoa cocida, pepino, tomate y cebolla.",
                "Adereza con el jugo de limón, sal, pimienta y cilantro.",
                "Mezcla bien y sirve fría."
            ),
            imagen = "receta_3"
        ),
        RecetaEntity(
            nombre = "Tacos de Pescado",
            descripcion = "Una opción rápida y sabrosa para los amantes del marisco.",
            tags = listOf("Pescado", "Mexicana", "Rápido"),
            porciones = 2,
            carbs = 25.5,
            protein = 30.0,
            grasa = 12.3,
            ingredientes = listOf(
                "2 filetes de pescado blanco",
                "1/2 limón",
                "Tortillas de maíz",
                "Col rallada",
                "Salsa picante",
                "Crema agria"
            ),
            preparacion = listOf(
                "Sazona el pescado con sal, pimienta y jugo de limón.",
                "Cocina el pescado a la parrilla o en un sartén hasta que esté cocido.",
                "Desmenuza el pescado y colócalo en las tortillas calientes.",
                "Agrega col rallada, salsa picante y crema agria al gusto.",
                "Sirve y disfruta de inmediato."
            ),
            imagen = "receta_4"
        )
    )
    recetaDao.insertAll(recetas)
}