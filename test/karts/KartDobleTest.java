package karts;

import static org.junit.Assert.assertEquals;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class KartDobleTest {

    private KartDoble kart;

    @Before
    public void preparar() {
        kart = new KartDoble(2);
    }

    @After
    public void limpiar() {
        kart = null;
    }

    @Test
    public void tieneTipoYTarifaDeDoble() {
        // Given
        String tipoEsperado = "DOBLE";
        int tarifaEsperada = 400;

        // When
        String tipo = kart.getTipo();
        int tarifa = kart.getTarifaPorHora();

        // Then
        assertEquals(tipoEsperado, tipo);
        assertEquals(tarifaEsperada, tarifa);
    }

    @Test
    public void calculaCostoDeRentaPorHoras() {
        // Given
        int horas = 2;

        // When
        int costo = kart.calcularCosto(horas);

        // Then
        assertEquals(800, costo);
    }
}
