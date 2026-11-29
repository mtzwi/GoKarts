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
}
