package usuarios;

import static org.junit.Assert;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class BuscarUsuarioTest {

    private RegistroUsuarios registro;

    @Before
    public void preparar() {
        registro = new RegistroUsuarios();
    }

    @After
    public void limpiar() {
        registro = null;
    }

    @Test
    public void probarBuscarUsuarioPorId() {
        // Given
        registro.registrarSocio("S1", "Ana");

        // When
        Usuario encontrado = registro.buscarPorId("S1");
        Usuario noEncontrado = registro.buscarPorId("S99");

        // Then
        assertNotNull(encontrado);
        assertEquals("Ana", encontrado.getNombre());
        assertNull(noEncontrado);
    }
}
