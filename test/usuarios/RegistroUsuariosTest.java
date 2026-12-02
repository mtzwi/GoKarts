package usuarios;

import java.util.ArrayList;
import org.junit.Assert;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class RegistroUsuariosTest {

    private RegistroUsuarios registro;
    private UsuarioDoble usuarioDoble;

    private static class UsuarioDoble extends Usuario {
        private int horas;
        private double descuento;

        UsuarioDoble(String id, String nombre, int horas, double descuento) {
            super(id, nombre);
            this.horas = horas;
            this.descuento = descuento;
        }

        @Override
        public String getTipo() {
            return "Doble";
        }

        @Override
        public int getMaximoHoras() {
            return horas;
        }

        @Override
        public double getPorcentajeDescuento() {
            return descuento;
        }
    }

    @Before
    public void preparar() {
        registro = new RegistroUsuarios();
        usuarioDoble = new UsuarioDoble("U1", "Prueba", 2, 0.10);
    }

    @After
    public void limpiar() {
        registro = null;
        usuarioDoble = null;
    }

    @Test
    public void probarRegistroYCopiaDeListaConDobleDePrueba() {
        // Given
        registro.registrarUsuario(usuarioDoble);

        // When
        ArrayList<Usuario> copia = registro.obtenerTodos();
        copia.clear();

        // Then
        Assert.assertEquals(1, registro.getCantidadUsuarios());
    }

    @Test
    public void registraSocioYVisitanteYLosEncuentraPorId() {
        // Given
        registro.registrarSocio("S1", "Ana");
        registro.registrarVisitante("V1", "Luis");

        // When
        Usuario socio = registro.buscarPorId("S1");
        Usuario visitante = registro.buscarPorId("V1");

        // Then
        Assert.assertEquals(2, registro.getCantidadUsuarios());
        Assert.assertEquals("Socio", socio.getTipo());
        Assert.assertEquals("Visitante", visitante.getTipo());
    }

    @Test
    public void rechazaIdDuplicado() {
        // Given
        registro.registrarSocio("S1", "Ana");

        // When
        IllegalArgumentException error = Assert.assertThrows(
            IllegalArgumentException.class,
            () -> registro.registrarVisitante("S1", "Luis")
        );

        // Then
        Assert.assertEquals("Ya existe un usuario registrado con el id: S1", error.getMessage());
        Assert.assertEquals(1, registro.getCantidadUsuarios());
    }

    @Test
    public void buscarIdInexistenteDevuelveNull() {
        // Given
        registro.registrarSocio("S1", "Ana");

        // When
        Usuario encontrado = registro.buscarPorId("NO-EXISTE");

        // Then
        Assert.assertNull(encontrado);
    }

    @Test
    public void rechazaIdVacioAlRegistrar() {
        // Given
        String idVacio = "";

        // When
        IllegalArgumentException error = Assert.assertThrows(
            IllegalArgumentException.class,
            () -> registro.registrarSocio(idVacio, "Ana")
        );

        // Then
        Assert.assertEquals("El id del usuario no puede estar vacío", error.getMessage());
    }
}
