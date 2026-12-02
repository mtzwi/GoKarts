package rentas;

import karts.Kart;

import org.junit.Test;
import org.junit.Assert;
import org.junit.After;
import org.junit.Before;

public class DetalleKartTest {
    Kart kart;

    @Before 
    public void setUp(){
        kart=new KartS(1);
    }
    @After 
    public void tearDown(){
        kart = null;
    }

    @Test public void calcularCostoTest(){
        //Given 
        DetalleKart detalle = new DetalleKart((kart), 2);
        //When
        double resultado = detalle.calcularCosto();
        //Then
        Assert.assertEquals(500, resultado, 0.001);
    }
   @Test
    public void crearDetalleCeroTest(){

    // Given
    int horas = 0;

    // When
    IllegalArgumentException excepcion = Assert.assertThrows(
        IllegalArgumentException.class,
        () -> new DetalleKart(kart, horas)
    );

    // Then
    Assert.assertEquals(
        "Las horas deben ser mayores que cero",
        excepcion.getMessage()
    );
}

}
