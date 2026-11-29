package usuarios;

import static org.junit.Assert.*;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class SocioLimiteTest {

    private Socio socio;

    @Before
    public void preparar() {
        socio = new Socio("S2", "Carlos");
    }

    @After
    public void limpiar() {
        socio = null;
    }

    @Test
    public void probarLimiteDeHorasYCalculoDeDescuento() {
        // Given
        double costo = 500.0;

        // When
        boolean puedeTresHoras = socio.puedeRentarHoras(3);
        boolean puedeCeroHoras = socio.puedeRentarHoras(0);
        double descuento = socio.calcularDescuento(costo);

        // Then
        assertFalse(puedeTresHoras);
        assertFalse(puedeCeroHoras);
        assertEquals(50.0, descuento, 0.01);
    }
}
