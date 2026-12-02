package rentas;

import org.junit.Test;
import org.junit.Assert;
import org.junit.Before;
import org.junit.After;

public class ReciboTest {
    Recibo recibo;
    DatosRecibo datos;

    @Before 
    public void setUp(){
        recibo = new Recibo();
        datos =  new DatosReciboS();
    }
    @After 
    public void tearDown(){
        recibo = null;
        datos = null;
    }
    @Test 
    public void generarReciboConDatosCorrectosTest(){
        //Given 
        DatosRecibo datosRecibo = datos;
        //When 
        String resultado = recibo.generar(datosRecibo);
        //Then
        Assert.assertTrue(resultado.contains("Usuario: Pedro"));
        Assert.assertTrue(resultado.contains("Subtotal: $700.0"));
        Assert.assertTrue(resultado.contains("Descuento: $70.0"));
        Assert.assertTrue(resultado.contains("Total: $630.0"));
    }
    @Test 
    public void generarReciboConRentaNulaTest(){
        //Given
        DatosRecibo renta = null;
        //When
        IllegalArgumentException error = Assert.assertThrows(
            IllegalArgumentException.class,
            () -> recibo.generar(renta)
        );
        //Then
        Assert.assertEquals("La renta no puede ser nula", error.getMessage());

    }
}
