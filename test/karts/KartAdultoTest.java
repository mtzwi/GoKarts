package karts;

import static org.junit.Assert.assertEquals;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class KartAdultoTest {

    private KartAdulto kart;

    @Before
    public void preparar() {
        kart = new KartAdulto(1);
    }

    @After
    public void limpiar() {
        kart = null;
    }

    @Test
    public void tieneTipoYTarifaDeAdulto() {
        // Given
        String tipoEsperado = "ADULTO";
        int tarifaEsperada = 300;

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
        assertEquals(600, costo);
    }
}
