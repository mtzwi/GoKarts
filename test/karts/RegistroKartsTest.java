package karts;

import java.util.ArrayList;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class RegistroKartsTest {

    private RegistroKarts registro;
    private Kart kartInfantil;
    private Kart kartAdulto;

    @Before
    public void preparar() {
        registro = new RegistroKarts();
        kartInfantil = new KartInfantil(1);
        kartAdulto = new KartAdulto(2);
    }

    @After
    public void limpiar() {
        registro = null;
        kartInfantil = null;
        kartAdulto = null;
    }

    @Test
    public void registraKartsYLosEncuentraPorNumero() {
        // Given
        registro.registrarKart(kartInfantil);
        registro.registrarKart(kartAdulto);

        // When
        Kart encontrado = registro.buscarPorNumero(2);

        // Then
        Assert.assertEquals(2, registro.getCantidadKarts());
        Assert.assertSame(kartAdulto, encontrado);
    }

    @Test
    public void rechazaKartNulo() {
        // Given
        Kart kartNulo = null;

        // When
        IllegalArgumentException error = Assert.assertThrows(
            IllegalArgumentException.class,
            () -> registro.registrarKart(kartNulo)
        );

        // Then
        Assert.assertEquals("El kart no puede ser nulo", error.getMessage());
    }

    @Test
    public void rechazaNumeroDeKartDuplicado() {
        // Given
        registro.registrarKart(kartInfantil);
        Kart otroKartMismoNumero = new KartDoble(1);

        // When
        IllegalArgumentException error = Assert.assertThrows(
            IllegalArgumentException.class,
            () -> registro.registrarKart(otroKartMismoNumero)
        );

        // Then
        Assert.assertEquals("Ya existe un kart con ese número", error.getMessage());
        Assert.assertEquals(1, registro.getCantidadKarts());
    }

    @Test
    public void devuelveSoloLosKartsDisponibles() {
        // Given
        registro.registrarKart(kartInfantil);
        registro.registrarKart(kartAdulto);
        kartAdulto.cambiarEstado(true);

        // When
        ArrayList<Kart> disponibles = registro.obtenerDisponibles();

        // Then
        Assert.assertEquals(1, disponibles.size());
        Assert.assertSame(kartInfantil, disponibles.get(0));
    }

    @Test
    public void devuelveCopiaDeTodosLosKarts() {
        // Given
        registro.registrarKart(kartInfantil);

        // When
        ArrayList<Kart> copia = registro.obtenerTodos();
        copia.clear();

        // Then
        Assert.assertEquals(1, registro.getCantidadKarts());
    }

    @Test
    public void buscarNumeroInexistenteDevuelveNull() {
        // Given
        registro.registrarKart(kartInfantil);

        // When
        Kart encontrado = registro.buscarPorNumero(99);

        // Then
        Assert.assertNull(encontrado);
    }
}
