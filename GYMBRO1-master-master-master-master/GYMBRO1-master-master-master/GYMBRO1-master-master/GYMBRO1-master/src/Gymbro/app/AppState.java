package Gymbro.app;

import Gymbro.logica.GestorCoaches;
import Gymbro.logica.GestorMembresias;
import Gymbro.logica.GestorRutinas;
import Gymbro.logica.GestorUsuarios;
import Gymbro.modelo.Coach;
import Gymbro.modelo.DatosFisicos;
import Gymbro.modelo.Membresia;
import Gymbro.modelo.ObjetivoUsuario;
import Gymbro.modelo.Usuario;

import java.util.ArrayList;

public class AppState {
    private final GestorUsuarios gestorUsuarios;
    private final GestorCoaches gestorCoaches;
    private final GestorMembresias gestorMembresias;
    private final GestorRutinas gestorRutinas;

    public AppState() {
        gestorUsuarios = new GestorUsuarios();
        gestorCoaches = new GestorCoaches();
        gestorMembresias = new GestorMembresias();
        gestorRutinas = new GestorRutinas();
        cargarDatosDemo();
    }

    public GestorUsuarios getGestorUsuarios() {
        return gestorUsuarios;
    }

    public GestorCoaches getGestorCoaches() {
        return gestorCoaches;
    }

    public GestorMembresias getGestorMembresias() {
        return gestorMembresias;
    }

    public GestorRutinas getGestorRutinas() {
        return gestorRutinas;
    }

    public String resumenCuentasDemo() {
        StringBuilder sb = new StringBuilder();
        sb.append("USUARIOS DE PRUEBA:\n");
        for (Usuario usuario : gestorUsuarios.getUsuariosRegistrados()) {
            sb.append("- ").append(usuario.getNombreDelUsuario())
                    .append("\n  mail: ").append(usuario.getEmail())
                    .append("\n  contraseña: ").append(usuario.getContrasena())
                    .append("\n  membresía: ").append(usuario.getMembresia().getTipoDeMembresia())
                    .append("\n  dias de ejercicio: ").append(usuario.getDiasDeEntrenamientoSeleccionados())
                    .append("\n");
        }
        sb.append("\nCOACHS DE PRUEBA:\n");
        for (Coach coach : gestorCoaches.getCoachesRegistrados()) {
            sb.append("- ").append(coach.getNombreDelCoach())
                    .append("\n  mail: ").append(coach.getEmail())
                    .append("\n  contraseña: ").append(coach.getContrasena())
                    .append("\n");
        }
        return sb.toString();
    }

    private void cargarDatosDemo() {
        try {
            if (gestorUsuarios.getUsuariosRegistrados().isEmpty()) {
                registrarUsuarioDemo(
                        "Usuario Gratis",
                        "usuario.gratis@gmail.com",
                        "1234",
                        68,
                        170,
                        "MASCULINO",
                        "NINGUNA",
                        "MANTENIMIENTO",
                        "GRATIS",
                        null,
                        null,
                        new String[]{"LUNES", "MIERCOLES", "VIERNES"}
                );
                registrarUsuarioDemo(
                        "Usuario Premium",
                        "usuario.premium@hotmail.com",
                        "1234",
                        74,
                        176,
                        "FEMENINO",
                        "NINGUNA",
                        "GANAR_MASA_MUSCULAR",
                        "PREMIUM",
                        "1234567812345678",
                        "123",
                        new String[]{"MARTES", "JUEVES", "SABADO"}
                );
            }

            if (gestorCoaches.getCoachesRegistrados().isEmpty()) {
                gestorCoaches.registrarCoach(new Coach("Coach Gratis", "GENERAL", "coach.gratis@gmail.com", "1234"));
                gestorCoaches.registrarCoach(new Coach("Coach Premium", "GENERAL", "coach.premium@hotmail.com", "1234"));
            }
        } catch (Exception e) {
            throw new IllegalStateException("No se pudieron cargar los datos de prueba: " + e.getMessage(), e);
        }
    }

    private void registrarUsuarioDemo(String nombre, String email, String contrasena,
                                      double peso, double altura, String genero,
                                      String condicion, String objetivo,
                                      String tipoMembresia, String tarjeta, String codigo,
                                      String[] dias) throws Exception {
        Membresia membresia = "PREMIUM".equals(tipoMembresia)
                ? gestorMembresias.seleccionarMembresia(tipoMembresia, tarjeta, codigo)
                : gestorMembresias.crearMembresiaBasica();

        Usuario usuario = new Usuario(
                nombre,
                email,
                contrasena,
                new DatosFisicos(peso, altura, genero, condicion),
                membresia,
                ObjetivoUsuario.valueOf(objetivo)
        );

        for (String dia : dias) {
            usuario.agregarDiaDeEntrenamientoSeleccionado(dia);
        }

        gestorUsuarios.registrarUsuario(usuario);
    }
}
