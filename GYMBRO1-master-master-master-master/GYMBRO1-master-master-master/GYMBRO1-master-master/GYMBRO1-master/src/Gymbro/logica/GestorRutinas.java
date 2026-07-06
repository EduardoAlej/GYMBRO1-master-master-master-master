package Gymbro.logica;

import Gymbro.modelo.*;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.ArrayList;

public class GestorRutinas {

    public Rutina generarRutinaGenerica(Usuario usuario, String nivel) throws Exception {
        if (usuario == null) {
            throw new Exception("El usuario no puede ser nulo.");
        }
        if (usuario.getMembresia() == null) {
            throw new Exception("El usuario no tiene una membresía activa.");
        }
        if (nivel == null || nivel.trim().isEmpty()) {
            throw new Exception("Debe ingresar un nivel de rutina.");
        }
        Rutina rutina;
        if (usuario.getMembresia().esPremium()) {
            if (usuario.getRutinaActual() instanceof RutinaPremium) {
                rutina = usuario.getRutinaActual();
                rutina.limpiarEjerciciosDelDia();
                rutina.setVersionDeRutina(rutina.getVersionDeRutina() + 1);
            } else {
                Coach coach = new Coach("Coach principal", "GENERAL");
                rutina = new RutinaPremium(coach);
                copiarDiasDelUsuario(rutina, usuario);
            }
        } else {
            if (usuario.getRutinaActual() instanceof RutinaGratis) {
                rutina = usuario.getRutinaActual();
                rutina.limpiarEjerciciosDelDia();
                rutina.setVersionDeRutina(rutina.getVersionDeRutina() + 1);
            } else {
                rutina = new RutinaGratis();
                copiarDiasDelUsuario(rutina, usuario);
            }
        }
        rutina.generarRutinaBase();
        AjustadorNivelRutina ajustador = new AjustadorNivelRutina();
        ajustador.ajustarRutinaPorNivel(rutina, nivel);
        usuario.setDiaActualRegistrado(siguienteDiaDeRutina(rutina, usuario.getDiaActualRegistrado()));
        usuario.setRutinaActual(rutina);
        return rutina;
    }
    public void agregarEjercicioManual(Usuario usuario, Ejercicio ejercicio) throws Exception {
        if (usuario == null) {
            throw new Exception("El usuario no puede ser nulo.");
        }
        if (ejercicio == null) {
            throw new Exception("El ejercicio no puede ser nulo.");
        }
        if (usuario.getRutinaActual() == null) {
            throw new Exception("El usuario no tiene una rutina activa.");
        }
        if (usuario.getRutinaActual() instanceof RutinaGratis) {
            ((RutinaGratis) usuario.getRutinaActual()).crearRutinaManual(ejercicio);
        } else if (usuario.getRutinaActual() instanceof RutinaPremium) {
            ((RutinaPremium) usuario.getRutinaActual()).crearRutinaManual(ejercicio);
        } else {
            throw new Exception("Tipo de rutina no reconocido.");
        }
    }
    public void generarRutinaConCoach(Usuario usuario, String nivel) throws Exception {
        if (usuario == null) {
            throw new Exception("El usuario no puede ser nulo.");
        }
        if (usuario.getMembresia() == null || !usuario.getMembresia().esPremium()) {
            throw new Exception("El usuario no tiene una membresía premium activa.");
        }
        if (nivel == null || nivel.trim().isEmpty()) {
            throw new Exception("Debe ingresar un nivel de rutina.");
        }
        RutinaPremium rutinaPremium;
        if (usuario.getRutinaActual() instanceof RutinaPremium) {
            rutinaPremium = (RutinaPremium) usuario.getRutinaActual();
            rutinaPremium.limpiarEjerciciosDelDia();
            rutinaPremium.setVersionDeRutina(rutinaPremium.getVersionDeRutina() +1);
        } else {
            Coach coach = new Coach("Coach principal", "GENERAL");
            rutinaPremium = new RutinaPremium(coach);
            copiarDiasDelUsuario(rutinaPremium, usuario);
        }
        rutinaPremium.generarRutinaConCoach(usuario);
        AjustadorNivelRutina ajustador = new AjustadorNivelRutina();
        ajustador.ajustarRutinaPorNivel(rutinaPremium, nivel);
        usuario.setRutinaActual(rutinaPremium);
    }

    public void generarRutinaEspecializada(Usuario usuario, String especializacion) throws Exception {
        if (usuario == null) {
            throw new Exception("El usuario no puede ser nulo.");
        }
        if (usuario.getMembresia() == null || !usuario.getMembresia().esPremium()) {
            throw new Exception("El usuario no tiene una membresía premium activa.");
        }
        if (especializacion == null || especializacion.trim().isEmpty()) {
            throw new Exception("Debe ingresar una especialización.");
        }

        RutinaPremium rutinaPremium;
        if (usuario.getRutinaActual() instanceof RutinaPremium) {
            rutinaPremium = (RutinaPremium) usuario.getRutinaActual();
            rutinaPremium.setVersionDeRutina(rutinaPremium.getVersionDeRutina() + 1);
        } else {
            Coach coach = new Coach("Coach principal", "GENERAL");
            rutinaPremium = new RutinaPremium(coach);
            copiarDiasDelUsuario(rutinaPremium, usuario);
        }

        rutinaPremium.generarRutinaEspecializada(especializacion);
        usuario.setRutinaActual(rutinaPremium);
    }
    public void revisarRutinaConCoach(Usuario usuario) throws Exception {
        if (usuario == null) {
            throw new Exception("El usuario no puede ser nulo.");
        }
        if (usuario.getMembresia() == null || !usuario.getMembresia().esPremium()) {
            throw new Exception("El usuario no tiene una membresía premium activa.");
        }
        if (usuario.getRutinaActual() == null || !(usuario.getRutinaActual() instanceof RutinaPremium)) {
            throw new Exception("El usuario no tiene una rutina premium activa.");
        }
        RutinaPremium rutinaPremium = (RutinaPremium) usuario.getRutinaActual();
        rutinaPremium.revisarRutinaConCoach();
    }
    public void registrarAsistencia(Usuario usuario, String dia) throws Exception {
        registrarAsistencia(usuario, dia, LocalDate.now().getMonthValue(), LocalDate.now().getDayOfMonth());
    }

    public void registrarAsistencia(Usuario usuario, String dia, int mes, int diaDelMes) throws Exception {
        if (usuario == null) {
            throw new Exception("El usuario no puede ser nulo.");
        }
        if (usuario.getRutinaActual() == null) {
            throw new Exception("El usuario no tiene una rutina activa.");
        }
        if (dia == null || dia.trim().isEmpty()) {
            throw new Exception("El dia de asistencia no puede estar vacio.");
        }

        validarMesYDia(mes, diaDelMes);
        LocalDate fecha;
        try {
            fecha = LocalDate.of(LocalDate.now().getYear(), mes, diaDelMes);
        } catch (DateTimeException e) {
            throw new Exception("La fecha ingresada no es valida.");
        }
        usuario.setFechaActualRegistrada(fecha, dia);
        usuario.getRutinaActual().registrarAsistencia(fecha, dia);
    }

    public void registrarCumplimiento(Usuario usuario, boolean cumplio) throws Exception {
        registrarCumplimiento(usuario, LocalDate.now().getMonthValue(), LocalDate.now().getDayOfMonth(), cumplio);
    }

    public void registrarCumplimiento(Usuario usuario, int mes, int diaDelMes, boolean cumplio) throws Exception {
        if (usuario == null) {
            throw new Exception("El usuario no puede ser nulo.");
        }
        if (usuario.getRutinaActual() == null) {
            throw new Exception("El usuario no tiene una rutina activa.");
        }

        validarMesYDia(mes, diaDelMes);
        LocalDate fecha;
        try {
            fecha = LocalDate.of(LocalDate.now().getYear(), mes, diaDelMes);
        } catch (DateTimeException e) {
            throw new Exception("La fecha ingresada no es valida.");
        }
        usuario.getRutinaActual().registrarCumplimiento(fecha, cumplio);
    }
    public String verAsistencia(Usuario usuario) throws Exception {
        if (usuario == null) {
            throw new Exception("El usuario no puede ser nulo.");
        }
        if (usuario.getRutinaActual() == null) {
            throw new Exception("El usuario no tiene una rutina activa.");
        }
        return usuario.getRutinaActual().generarResumenDeAsistencia();
    }
    public String verRutinaDelDia(Usuario usuario) throws Exception {
        if (usuario == null) {
            throw new Exception("El usuario no puede ser nulo.");
        }
        if (usuario.getRutinaActual() == null) {
            throw new Exception("El usuario no tiene una rutina activa.");
        }
        if (usuario.getRutinaActual().getEjerciciosDelDia().isEmpty()) {
            throw new Exception("La rutina del usuario no tiene ejercicios asignados para el día actual.");
        }
        StringBuilder sb = new StringBuilder();
        sb.append("RUTINA DEL DÍA:\n");
        for (Ejercicio ejercicio : usuario.getRutinaActual().getEjerciciosDelDia()) {
            sb.append("\n");
            sb.append(ejercicio.toString()).append("\n");
        }
        return sb.toString();
    }
    private void copiarDiasDelUsuario(Rutina rutina, Usuario usuario) throws Exception {
        if (usuario.getDiasDeEntrenamientoSeleccionados().isEmpty()) {
            throw new Exception("Primero debe seleccionar los dias de entrenamiento.");
        }
        for (String dia : usuario.getDiasDeEntrenamientoSeleccionados()) {
            rutina.agregarDiaDeEntrenamiento(dia);
        }
    }

    private String siguienteDiaDeRutina(Rutina rutina, String diaActual) throws Exception {
        if (rutina.getDiasDeEntrenamiento().isEmpty()) {
            throw new Exception("La rutina no tiene dias de entrenamiento definidos.");
        }

        if (diaActual == null || diaActual.trim().isEmpty()) {
            return rutina.getDiasDeEntrenamiento().get(0);
        }

        String diaActualMayus = diaActual.trim().toUpperCase();
        int indiceActual = rutina.getDiasDeEntrenamiento().indexOf(diaActualMayus);
        if (indiceActual < 0) {
            return rutina.getDiasDeEntrenamiento().get(0);
        }

        int siguienteIndice = (indiceActual + 1) % rutina.getDiasDeEntrenamiento().size();
        return rutina.getDiasDeEntrenamiento().get(siguienteIndice);
    }

    private void validarMesYDia(int mes, int diaDelMes) throws Exception {
        if (mes <= 0 || mes > 12) {
            throw new Exception("El mes debe estar entre 1 y 12.");
        }
        if (diaDelMes <= 0 || diaDelMes > 31) {
            throw new Exception("El dia debe estar entre 1 y 31.");
        }
    }
}