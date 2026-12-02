package rentas;

import usuarios.*;
import karts.*;

import org.junit.Test;
import org.junit.Assert;
import org.junit.Before;
import org.junit.After;

public class RentasTest {
    Usuario socio;
    Usuario visitante;
    Kart kartInfantil;
    Kart kartAdulto;

    @Before 
    public void setUp(){
        RegistroUsuarios registro = new RegistroUsuarios();
        socio = registro.registrarSocio("01", "Carlos");
        visitante = registro.registrarVisitante("02", "Ana");

        kartInfantil = new KartInfantil(1);
        kartAdulto  = new KartAdulto(2);
    }

    @After 
    public void tearDown(){
        socio =null;
        visitante = null;
        kartInfantil = null;
        kartAdulto= null;
    }
    @Test 
    public void calcularImportesDeRentaTest(){
        //Given 
        Renta renta = new Renta(socio);
        renta.agregarKartRenta(kartInfantil, 2);
        renta.agregarKartRenta(kartAdulto, 1);
        //When 
        double subtotal = renta.calcularSubtotal();
        double descuento= renta.calcularDescuento();
        double total = renta.calcularTotal();
        //Then
        Assert.assertEquals(700, subtotal, 0.001);
        Assert.assertEquals(70, descuento, 0.001);
        Assert.assertEquals(630, total, 0.001);
    }
    @Test
public void agregarKartVisitanteConDosHoras(){

    // Given
    Renta renta = new Renta(visitante);

    // When
    IllegalArgumentException excepcion = Assert.assertThrows(
        IllegalArgumentException.class,
        () -> renta.agregarKartRenta(kartInfantil, 2)
    );

    // Then
    Assert.assertEquals(
        "Las horas superan el límite permitido por el usuario",
        excepcion.getMessage()
    );

    Assert.assertEquals(0, renta.getDetalles().size());
    }

    @Test
    public void rechazaUsuarioNulo() {
        // Given
        Usuario usuarioNulo = null;

        // When
        IllegalArgumentException error = Assert.assertThrows(
            IllegalArgumentException.class,
            () -> new Renta(usuarioNulo)
        );

        // Then
        Assert.assertEquals("El usuario no puede ser nulo", error.getMessage());
    }

    @Test
    public void rechazaIniciarRentaSinKarts() {
        // Given
        Renta renta = new Renta(socio);

        // When
        IllegalStateException error = Assert.assertThrows(
            IllegalStateException.class,
            () -> renta.iniciar()
        );

        // Then
        Assert.assertEquals("Una renta debe contener al menos un kart", error.getMessage());
    }

    @Test
    public void rechazaMasDeTresKartsEnUnaRenta() {
        // Given
        Renta renta = new Renta(socio);
        renta.agregarKartRenta(kartInfantil, 1);
        renta.agregarKartRenta(kartAdulto, 1);
        renta.agregarKartRenta(new KartDoble(3), 1);

        // When
        IllegalArgumentException error = Assert.assertThrows(
            IllegalArgumentException.class,
            () -> renta.agregarKartRenta(new KartInfantil(4), 1)
        );

        // Then
        Assert.assertEquals("Una renta no puede tener más de tres karts", error.getMessage());
        Assert.assertEquals(3, renta.getDetalles().size());
    }

    @Test
    public void rechazaKartOcupadoAlAgregar() {
        // Given
        kartInfantil.cambiarEstado(true);
        Renta renta = new Renta(socio);

        // When
        IllegalStateException error = Assert.assertThrows(
            IllegalStateException.class,
            () -> renta.agregarKartRenta(kartInfantil, 1)
        );

        // Then
        Assert.assertEquals("El kart 1 se encuentra ocupado", error.getMessage());
        Assert.assertEquals(0, renta.getDetalles().size());
    }

    @Test
    public void rechazaKartDuplicadoEnLaRenta() {
        // Given
        Renta renta = new Renta(socio);
        renta.agregarKartRenta(kartInfantil, 1);

        // When
        IllegalArgumentException error = Assert.assertThrows(
            IllegalArgumentException.class,
            () -> renta.agregarKartRenta(kartInfantil, 1)
        );

        // Then
        Assert.assertEquals("El kart ya se encuentra en la renta", error.getMessage());
        Assert.assertEquals(1, renta.getDetalles().size());
    }

    @Test
    public void rechazaAgregarKartDespuesDeIniciar() {
        // Given
        Renta renta = new Renta(socio);
        renta.agregarKartRenta(kartInfantil, 1);
        renta.iniciar();

        // When
        IllegalArgumentException error = Assert.assertThrows(
            IllegalArgumentException.class,
            () -> renta.agregarKartRenta(kartAdulto, 1)
        );

        // Then
        Assert.assertEquals("No se puede modificar una renta iniciada o finalizada", error.getMessage());
    }

    @Test
    public void rechazaAgregarKartDespuesDeFinalizar() {
        // Given
        Renta renta = new Renta(socio);
        renta.agregarKartRenta(kartInfantil, 1);
        renta.iniciar();
        renta.finalizar();

        // When
        IllegalArgumentException error = Assert.assertThrows(
            IllegalArgumentException.class,
            () -> renta.agregarKartRenta(kartAdulto, 1)
        );

        // Then
        Assert.assertEquals("No se puede modificar una renta iniciada o finalizada", error.getMessage());
    }

    @Test
    public void rechazaFinalizarRentaNoIniciada() {
        // Given
        Renta renta = new Renta(socio);
        renta.agregarKartRenta(kartInfantil, 1);

        // When
        IllegalStateException error = Assert.assertThrows(
            IllegalStateException.class,
            () -> renta.finalizar()
        );

        // Then
        Assert.assertEquals("La renta no se encuentra iniciada", error.getMessage());
        Assert.assertFalse(renta.estaFinalizada());
    }

    @Test
    public void finalizarRentaLiberaSusKarts() {
        // Given
        Renta renta = new Renta(socio);
        renta.agregarKartRenta(kartInfantil, 1);
        renta.agregarKartRenta(kartAdulto, 1);
        renta.iniciar();

        // When
        renta.finalizar();

        // Then
        Assert.assertFalse(kartInfantil.getEstado());
        Assert.assertFalse(kartAdulto.getEstado());
        Assert.assertTrue(renta.estaFinalizada());
    }
}
