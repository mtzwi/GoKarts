package usuarios;

import org.junit.Assert;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class SocioTest {

    private Socio socio;

    @Before
    public void preparar() {
        socio = new Socio("S1", "Ana");
    }

    @After
    public void limpiar() {
        socio = null;
    }

    @Test
    public void probarHorasYDescuentoDeSocio() {
        // Given
        double costo = 200.0;

        // When
        boolean puedeRentarDosHoras = socio.puedeRentarHoras(2);
        double totalConDescuento = socio.calcularTotalFinal(costo);

        // Then
        Assert.assertTrue(puedeRentarDosHoras);
        Assert.assertEquals(180.0, totalConDescuento, 0.01);
    }
}
