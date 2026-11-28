package usuarios;

import java.util.ArrayList;

public class RegistroUsuarios {
    private ArrayList<Usuario> usuarios;

    public RegistroUsuarios() {
        this.usuarios = new ArrayList<>();
    }

    public Usuario registrarSocio(String id, String nombre) {
        Socio nuevoSocio = new Socio(id, nombre);
        registrarUsuario(nuevoSocio);
        return nuevoSocio;
    }

    public Usuario registrarVisitante(String id, String nombre) {
        Visitante nuevoVisitante = new Visitante(id, nombre);
        registrarUsuario(nuevoVisitante);
        return nuevoVisitante;
    }

    void registrarUsuario(Usuario nuevoUsuario) {
        if (nuevoUsuario == null) {
            throw new IllegalArgumentException("El usuario no puede ser nulo");
        }
        if (buscarPorId(nuevoUsuario.getId()) != null) {
            throw new IllegalArgumentException("Ya existe un usuario registrado con el id: " + nuevoUsuario.getId());
        }
        usuarios.add(nuevoUsuario);
    }

    public Usuario buscarPorId(String id) {
        if (id == null || id.equals("")) {
            throw new IllegalArgumentException("El id a buscar no puede estar vacío");
        }
        for (int i = 0; i < usuarios.size(); i++) {
            Usuario actual = usuarios.get(i);
            if (actual.getId().equals(id)) {
                return actual;
            }
        }
        return null;
    }

    public ArrayList<Usuario> obtenerTodos() {
        return new ArrayList<>(usuarios);
    }

    public int getCantidadUsuarios() {
        return usuarios.size();
    }
}
