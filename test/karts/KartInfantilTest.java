package karts;

import static org.junit.Assert.assertEquals;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class KartInfantilTest {

    private KartInfantil kart;

    @Before
    public void preparar() {
        kart = new KartInfantil(3);
    }

    @After
    public void limpiar() {
        kart = null;
    }

    @Test
    public void tieneTipoYTarifaInfantil() {
        // Given
        String tipoEsperado = "INFANTIL";
        int tarifaEsperada = 200;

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
        assertEquals(400, costo);
    }
}
