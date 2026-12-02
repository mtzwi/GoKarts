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
}
