package com.jesus.a39puntosdefe

import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import androidx.test.ext.junit.runners.AndroidJUnit4

/**
 * Prueba instrumentada: los textos de lectura viven en assets y solo se
 * pueden abrir en un dispositivo o emulador. Verifica que los 39 archivos
 * existen y no están vacíos, y que las lecturas más largas están divididas
 * en párrafos legibles en vez de ser un solo bloque de texto.
 */
@RunWith(AndroidJUnit4::class)
class FaithPointAssetsInstrumentedTest {
    @Test
    fun allThirtyNineReadingFilesExistAndAreNotEmpty() {
        val assets = InstrumentationRegistry.getInstrumentation().targetContext.assets
        (1..39).forEach { pointId ->
            val name = "faith_points/point_${pointId.toString().padStart(2, '0')}.txt"
            val text = assets.open(name).bufferedReader().use { it.readText() }
            assertTrue("El archivo $name no debe estar vacío", text.isNotBlank())
        }
    }

    @Test
    fun longestReadingsAreSplitIntoParagraphs() {
        val assets = InstrumentationRegistry.getInstrumentation().targetContext.assets
        listOf(2, 39).forEach { pointId ->
            val name = "faith_points/point_${pointId.toString().padStart(2, '0')}.txt"
            val text = assets.open(name).bufferedReader().use { it.readText() }
            val paragraphs = text.split("\n\n").map { it.trim() }.filter { it.isNotEmpty() }
            assertTrue("El punto $pointId debe estar dividido en párrafos", paragraphs.size >= 3)
            assertTrue(
                "Los párrafos del punto $pointId deben ser legibles",
                paragraphs.all { it.split(Regex("\\s+")).size <= 200 }
            )
        }
    }
}
