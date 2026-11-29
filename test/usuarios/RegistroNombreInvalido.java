package usuarios;

import static org.junit.Assert.*;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class UsuarioExcepcionTest {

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
    public void probarErrorSiNombreEstaVacio() {
        // Given
        String id = "S2";
        String nombreVacio = "";

        // When
        IllegalArgumentException error = assertThrows(
            IllegalArgumentException.class,
            () -> registro.registrarSocio(id, nombreVacio)
        );

        // Then
        assertEquals("El nombre del usuario no puede estar vacío", error.getMessage());
    }
}
