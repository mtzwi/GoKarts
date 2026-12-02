package rentas;

import usuarios.*;
import karts.*;

import org.junit.Test;
import org.junit.Assert;
import org.junit.Before;
import org.junit.After;

public class RegistroRentaTest {

    RegistroRenta registroRentas;
    Usuario socio;
    Kart kart1;
    Kart kart2;
    
    @Before 
    public void setUp(){
        RegistroUsuarios registroUsuarios = new RegistroUsuarios();
        socio = registroUsuarios.registrarSocio("01", "Carlos");
        registroRentas = new RegistroRenta();
        kart1 = new KartInfantil(1);
        kart2 = new KartAdulto (2);
    }
    @After
    public void tearDown(){
        registroRentas = null;
        socio = null;
        kart1 = null;
        kart2 = null;
    }
    @Test 
    public void registrarRentaValidaTest(){
        //Given 
        Renta renta = new Renta(socio);
        renta.agregarKartRenta(kart1,2);
        int contadorInicial = registroRentas.getCantidadRentas();
        //When 
        registroRentas.registrarRenta(renta);
        //Then
        Assert.assertTrue(registroRentas.getRentas().contains(renta));
        Assert.assertEquals(1, registroRentas.getRentas().size());
        Assert.assertEquals(contadorInicial+1, registroRentas.getCantidadRentas());
        Assert.assertTrue(kart1.getEstado());

    }
   @Test
    public void registrarRentaConKartOcupadoTest(){

        // Given
        Renta renta = new Renta(socio);

        renta.agregarKartRenta(kart1, 1);
        renta.agregarKartRenta(kart2, 1);

     kart2.cambiarEstado(true);

     // When
     IllegalArgumentException excepcion = Assert.assertThrows(
            IllegalArgumentException.class,
            () -> registroRentas.registrarRenta(renta)
        );

     // Then
     Assert.assertEquals(
          "El kart 2 se encuentra ocupado",
          excepcion.getMessage()
     );

     Assert.assertEquals(0, registroRentas.getCantidadRentas());
     Assert.assertEquals(0, registroRentas.getRentas().size());
     Assert.assertFalse(kart1.getEstado());
     Assert.assertTrue(kart2.getEstado());
    }

    @Test
    public void rechazaRentaNula() {
        // Given
        Renta rentaNula = null;

        // When
        IllegalArgumentException error = Assert.assertThrows(
            IllegalArgumentException.class,
            () -> registroRentas.registrarRenta(rentaNula)
        );

        // Then
        Assert.assertEquals("La renta no puede ser nula", error.getMessage());
    }

    @Test
    public void rechazaRentaDuplicada() {
        // Given
        Renta renta = new Renta(socio);
        renta.agregarKartRenta(kart1, 1);
        registroRentas.registrarRenta(renta);

        // When
        IllegalArgumentException error = Assert.assertThrows(
            IllegalArgumentException.class,
            () -> registroRentas.registrarRenta(renta)
        );

        // Then
        Assert.assertEquals("La renta ya se encuentra registrada", error.getMessage());
        Assert.assertEquals(1, registroRentas.getCantidadRentas());
    }

    @Test
    public void finalizarRentaLiberaSusKarts() {
        // Given
        Renta renta = new Renta(socio);
        renta.agregarKartRenta(kart1, 1);
        registroRentas.registrarRenta(renta);

        // When
        registroRentas.finalizarRenta(renta);

        // Then
        Assert.assertFalse(kart1.getEstado());
        Assert.assertTrue(renta.estaFinalizada());
    }

    @Test
    public void rechazaFinalizarRentaNoRegistrada() {
        // Given
        Renta renta = new Renta(socio);
        renta.agregarKartRenta(kart1, 1);

        // When
        IllegalArgumentException error = Assert.assertThrows(
            IllegalArgumentException.class,
            () -> registroRentas.finalizarRenta(renta)
        );

        // Then
        Assert.assertEquals("La renta no se encuentra registrada", error.getMessage());
        Assert.assertFalse(kart1.getEstado());
    }

    @Test
    public void getRentasDevuelveUnaCopia() {
        // Given
        Renta renta = new Renta(socio);
        renta.agregarKartRenta(kart1, 1);
        registroRentas.registrarRenta(renta);

        // When
        registroRentas.getRentas().clear();

        // Then
        Assert.assertEquals(1, registroRentas.getRentas().size());
    }

    @Test
    public void contadorDeRentasEsPorInstancia() {
        // Given
        Renta renta = new Renta(socio);
        renta.agregarKartRenta(kart1, 1);
        registroRentas.registrarRenta(renta);
        RegistroRenta otroRegistro = new RegistroRenta();

        // When
        int totalOtroRegistro = otroRegistro.getCantidadRentas();

        // Then
        Assert.assertEquals(1, registroRentas.getCantidadRentas());
        Assert.assertEquals(0, totalOtroRegistro);
    }

}
