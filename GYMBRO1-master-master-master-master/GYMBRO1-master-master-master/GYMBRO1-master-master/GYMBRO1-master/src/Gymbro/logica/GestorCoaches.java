package Gymbro.logica;

import Gymbro.modelo.Coach;

import java.util.ArrayList;

public class GestorCoaches {
    private final ArrayList<Coach> coachesRegistrados;
    private Coach coachActivo;

    public GestorCoaches() {
        coachesRegistrados = new ArrayList<>();
        coachActivo = null;
    }

    public void registrarCoach(Coach coach) throws Exception {
        if (coach == null) {
            throw new IllegalArgumentException("El coach no puede ser nulo.");
        }

        validarEmail(coach.getEmail());

        for (Coach coachExistente : coachesRegistrados) {
            if (coachExistente.getEmail() != null && coachExistente.getEmail().equalsIgnoreCase(coach.getEmail())) {
                throw new Exception("Ya existe un coach registrado con este email.");
            }
        }

        coachesRegistrados.add(coach);
    }

    public void iniciarSesion(String email, String contrasena) throws Exception {
        validarEmail(email);

        if (contrasena == null || contrasena.trim().isEmpty()) {
            throw new IllegalArgumentException("La contraseña no puede estar vacía.");
        }

        for (Coach coach : coachesRegistrados) {
            if (coach.getEmail() != null
                    && coach.getEmail().equalsIgnoreCase(email)
                    && coach.getContrasena() != null
                    && coach.getContrasena().equals(contrasena)) {
                coachActivo = coach;
                return;
            }
        }

        throw new Exception("Email o contraseña incorrectos.");
    }

    public void cerrarSesion() throws Exception {
        if (coachActivo == null) {
            throw new Exception("No hay ningún coach activo para cerrar sesión.");
        }
        coachActivo = null;
    }

    public Coach getCoachActivo() throws Exception {
        if (coachActivo == null) {
            throw new Exception("No hay ningún coach activo.");
        }
        return coachActivo;
    }

    public boolean haySesionActiva() {
        return coachActivo != null;
    }

    public ArrayList<Coach> getCoachesRegistrados() {
        return coachesRegistrados;
    }

    private void validarEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("El email no puede estar vacío.");
        }

        String valor = email.trim().toLowerCase();
        if (!valor.matches("^[A-Za-z0-9._%+-]+@(gmail|hotmail)\\.com$")) {
            throw new IllegalArgumentException("El email debe terminar en gmail.com o hotmail.com.");
        }
    }
}
