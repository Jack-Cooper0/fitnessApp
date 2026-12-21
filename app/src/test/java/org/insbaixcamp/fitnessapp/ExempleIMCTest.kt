package org.insbaixcamp.fitnessapp

import org.insbaixcamp.fitnessapp.tools.CalcularImc
import org.junit.Assert.assertEquals
import org.junit.Test

class ExempleIMCTest {
    @Test
    fun calcularIMC_pes70Alcada170_retorna2422() {
        // Arrange
        val pes = 70.0
        val alcada = 170

        // Act
        val resultat = CalcularImc.calcularImc(pes, alcada)

        // Assert
        assertEquals(24.22, resultat, 0.1)
    }
}
