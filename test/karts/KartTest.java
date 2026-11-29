package karts;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertThrows;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class KartTest {

    private Kart kart;

    @Before
    public void preparar() {
        kart = new KartDePrueba(1);
    }

    @After
    public void limpiar() {
        kart = null;
    }

    @Test
    public void permiteLiberarUnKartQueYaEstabaEnUso() {
        // Given
        kart.cambiarEstado(true);

        // When
        kart.cambiarEstado(false);

        // Then
        assertFalse(kart.getEstado());
    }

    @Test
    public void noPermiteMarcarEnUsoUnKartQueYaEstaEnUso() {
        // Given
        kart.cambiarEstado(true);

        // When
        IllegalStateException error = assertThrows(
            IllegalStateException.class,
            () -> kart.cambiarEstado(true)
        );

        // Then
        assertEquals("El kart #1 ya está en uso.", error.getMessage());
        assertTrue(kart.getEstado());
    }

    @Test
    public void rechazaHorasDeRentaNoPositivas() {
        // Given
        int horasInvalidas = 0;

        // When
        IllegalArgumentException error = assertThrows(
            IllegalArgumentException.class,
            () -> kart.calcularCosto(horasInvalidas)
        );

        // Then
        assertEquals("Las horas de renta deben ser mayores que cero.", error.getMessage());
    }

    @Test
    public void calculaCostoDeLaClaseBaseConUnDobleDePrueba() {
        // Given
        int horas = 3;

        // When
        int costo = kart.calcularCosto(horas);

        // Then
        assertEquals(225, costo);
    }

    @Test
    public void rechazaUnNumeroDeKartNoPositivo() {
        // Given
        int numeroInvalido = 0;

        // When
        IllegalArgumentException error = assertThrows(
            IllegalArgumentException.class,
            () -> new KartDePrueba(numeroInvalido)
        );

        // Then
        assertEquals("El número de kart debe ser mayor que cero.", error.getMessage());
    }

    private static class KartDePrueba extends Kart {

        private KartDePrueba(int numero) {
            super(numero);
        }

        @Override
        public String getTipo() {
            return "PRUEBA";
        }

        @Override
        public int getTarifaPorHora() {
            return 75;
        }
    }
}
