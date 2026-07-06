package Gymbro.logica;

import Gymbro.modelo.Usuario;

import java.util.ArrayList;

public class GestorUsuarios {
    private ArrayList<Usuario> usuariosRegistrados;
    private Usuario usuarioActivo;

    public GestorUsuarios() {
        usuariosRegistrados = new ArrayList<>();
        usuarioActivo = null;
    }

    public void registrarUsuario(Usuario usuario) throws Exception {
        if (usuario == null) {
            throw new IllegalArgumentException("El usuario no puede ser nulo");
        }
        if (usuario.getNombreDelUsuario() == null || usuario.getNombreDelUsuario().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del usuario no puede estar vacío");
        }
        if (!soloLetrasYEspacios(usuario.getNombreDelUsuario())) {
            throw new IllegalArgumentException("El nombre del usuario solo puede contener letras y espacios");
        }
        if (usuario.getEmail() == null || usuario.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("El email del usuario no puede estar vacío");
        }
        if (usuario.getContrasena() == null || usuario.getContrasena().trim().isEmpty()) {
            throw new IllegalArgumentException("La contraseña del usuario no puede estar vacía");
        }
        for (Usuario usuarioExistente : usuariosRegistrados) {
            if (usuarioExistente.getEmail().equalsIgnoreCase(usuario.getEmail())) {
                throw new Exception("Ya existe un usuario registrado con este email");
            }
        }
        usuariosRegistrados.add(usuario);
    }
    public void iniciarSesion(String email, String contrasena) throws Exception {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("El email no puede estar vacío");
        }
        validarEmail(email);
        if (contrasena == null || contrasena.trim().isEmpty()) {
            throw new IllegalArgumentException("La contraseña no puede estar vacía");
        }
        for (Usuario usuario : usuariosRegistrados) {
            if (usuario.getEmail().equalsIgnoreCase(email) && usuario.getContrasena().equals(contrasena)) {
                usuarioActivo = usuario;
                return;
            }
        }
        throw new Exception("Email o contraseña incorrectos");
    }
    public void cerrarSesion() throws Exception {
        if (usuarioActivo == null) {
            throw new Exception("No hay ningún usuario activo para cerrar sesión");
        }
        usuarioActivo = null;
    }
    public Usuario getUsuarioActivo() throws Exception {
        if (usuarioActivo == null) {
            throw new Exception("No hay ningún usuario activo");
        }
        return usuarioActivo;
    }
    public boolean haySesionActiva() {
        return usuarioActivo != null;
    }
    public ArrayList<Usuario> getUsuariosRegistrados() {
        return usuariosRegistrados;
    }
    private boolean soloLetrasYEspacios(String texto) {
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (!Character.isLetter(c) && !Character.isWhitespace(c)) {
                return false;
            }
        }
        return true;
    }

    private void validarEmail(String email) {
        String valor = email.trim().toLowerCase();
        if (!valor.matches("^[A-Za-z0-9._%+-]+@(gmail|hotmail)\\.com$")) {
            throw new IllegalArgumentException("El email debe terminar en gmail.com o hotmail.com");
        }
    }
}
