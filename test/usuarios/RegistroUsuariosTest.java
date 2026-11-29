package usuarios;

import static org.junit.Assert.*;
import java.util.ArrayList;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class RegistroUsuariosTest {

    private RegistroUsuarios registro;
    private UsuarioDoble usuarioDoble;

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
        assertEquals(1, registro.getCantidadUsuarios());
    }
}
