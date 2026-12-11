package org.insbaixcamp.fitnessapp

import org.insbaixcamp.fitnessapp.tools.CalcularImc
import org.junit.Assert.assertEquals
import org.junit.Test

class CalcularImcTest {

    @Test
    fun calcularImc_pesNormal_retorna2422() {
        // Arrange
        val pesActual = 70.0
        val altura = 170

        // Act
        val imc = CalcularImc.calcularImc(pesActual, altura)

        // Assert
        assertEquals(24.22, imc, 0.1)
    }

    @Test
    fun calcularImc_pesNormalDiferent_retorna2623() {
        // Arrange
        val pesActual = 85.0
        val altura = 180

        // Act
        val imc = CalcularImc.calcularImc(pesActual, altura)

        // Assert
        assertEquals(26.23, imc, 0.1)
    }

    @Test
    fun calcularImc_pesZero_retornaZero() {
        // Arrange
        val pesActual = 0.0
        val altura = 170

        // Act
        val imc = CalcularImc.calcularImc(pesActual, altura)

        // Assert
        assertEquals(0.0, imc, 0.001)
    }

    @Test
    fun calcularImc_alcadaZero_retornaZero() {
        // Arrange
        val pesActual = 70.0
        val altura = 0

        // Act
        val imc = CalcularImc.calcularImc(pesActual, altura)

        // Assert
        assertEquals(0.0, imc, 0.001)
    }

    @Test
    fun calcularImc_pesNegatiu_retornaZero() {
        // Arrange
        val pesActual = -70.0
        val altura = 170

        // Act
        val imc = CalcularImc.calcularImc(pesActual, altura)

        // Assert
        assertEquals(0.0, imc, 0.001)
    }

    @Test
    fun calcularImc_alcadaNegativa_retornaZero() {
        // Arrange
        val pesActual = 70.0
        val altura = -170

        // Act
        val imc = CalcularImc.calcularImc(pesActual, altura)

        // Assert
        assertEquals(0.0, imc, 0.001)
    }
}
