package controlador;

import java.util.ArrayList;
import java.util.List;
import modelo.Usuario;

public class ControladorLogin {

    private final List<Usuario> usuariosRegistrados;
    private Usuario usuarioActivo;

    public ControladorLogin() {
        this.usuariosRegistrados = new ArrayList<>();
        cargarUsuariosPorDefecto();
    }

    private void cargarUsuariosPorDefecto() {
        usuariosRegistrados.add(new Usuario("admin", "admin123", "ADMIN", "Administrador General"));
        usuariosRegistrados.add(new Usuario("recepcion", "recep123", "RECEPCIONISTA", "Recepcionista Turno Dia"));
    }

    public boolean autenticar(String nombreUsuario, String clave) {
        if (nombreUsuario == null || clave == null) {
            return false;
        }
        for (Usuario u : usuariosRegistrados) {
            if (u.getNombreUsuario().equals(nombreUsuario.trim()) && u.getClave().equals(clave)) {
                usuarioActivo = u;
                return true;
            }
        }
        return false;
    }

    public void cerrarSesion() {
        usuarioActivo = null;
    }

    public Usuario getUsuarioActivo() {
        return usuarioActivo;
    }

    public List<Usuario> getUsuariosRegistrados() {
        return usuariosRegistrados;
    }
}