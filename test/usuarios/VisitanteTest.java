package usuarios;

import static org.junit.Assert.*;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class VisitanteTest {

    private Visitante visitante;

    @Before
    public void preparar() {
        visitante = new Visitante("V1", "Luis");
    }

    @After
    public void limpiar() {
        visitante = null;
    }

    @Test
    public void probarHorasYSinDescuentoDeVisitante() {
        // Given
        double costo = 300.0;

        // When
        boolean puedeUnaHora = visitante.puedeRentarHoras(1);
        boolean puedeDosHoras = visitante.puedeRentarHoras(2);
        double totalFinal = visitante.calcularTotalFinal(costo);

        // Then
        assertTrue(puedeUnaHora);
        assertFalse(puedeDosHoras);
        assertEquals(300.0, totalFinal, 0.01);
    }
}
