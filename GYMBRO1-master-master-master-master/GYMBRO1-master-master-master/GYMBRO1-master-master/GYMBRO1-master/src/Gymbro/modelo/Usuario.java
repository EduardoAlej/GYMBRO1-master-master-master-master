package Gymbro.modelo;

import java.util.ArrayList;
import java.time.LocalDate;

public class Usuario {
    private String nombreDelUsuario;
    private String email;
    private String contrasena;
    private DatosFisicos datosFisicos;
    private Membresia membresia;
    private ObjetivoUsuario objetivoActual;
    private Rutina rutinaActual;
    private String diaActualRegistrado;
    private LocalDate fechaActualRegistrada;
    private ArrayList<String> diasDeEntrenamientoSeleccionados;

    public Usuario(String nombreDelUsuario, String email, String contrasena,
                   DatosFisicos datosFisicos, Membresia membresia,
                   ObjetivoUsuario objetivoActual) {
        setNombreDelUsuario(nombreDelUsuario);
        setEmail(email);
        setContrasena(contrasena);
        setDatosFisicos(datosFisicos);
        setMembresia(membresia);
        setObjetivoActual(objetivoActual);
        this.rutinaActual = null;
        this.diaActualRegistrado = "";
        this.fechaActualRegistrada = null;
        this.diasDeEntrenamientoSeleccionados = new ArrayList<>();
    }

    public String getNombreDelUsuario() {
        return nombreDelUsuario;
    }

    public void setNombreDelUsuario(String nombreDelUsuario) {
        if (nombreDelUsuario == null || nombreDelUsuario.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del usuario no puede estar vacio.");
        }
        this.nombreDelUsuario = nombreDelUsuario.trim();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("El email no puede estar vacio.");
        }

        String valor = email.trim().toLowerCase();

        if (!valor.matches("^[A-Za-z0-9._%+-]+@(gmail|hotmail)\\.com$")) {
            throw new IllegalArgumentException("El email debe ser valido y terminar en gmail.com o hotmail.com.");
        }

        this.email = valor;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        if (contrasena == null || contrasena.trim().isEmpty()) {
            throw new IllegalArgumentException("La contrasena no puede estar vacia.");
        }
        this.contrasena = contrasena.trim();
    }

    public DatosFisicos getDatosFisicos() {
        return datosFisicos;
    }

    public void setDatosFisicos(DatosFisicos datosFisicos) {
        if (datosFisicos == null) {
            throw new IllegalArgumentException("Los datos fisicos no pueden ser nulos.");
        }
        this.datosFisicos = datosFisicos;
    }

    public Membresia getMembresia() {
        return membresia;
    }

    public void setMembresia(Membresia membresia) {
        if (membresia == null) {
            throw new IllegalArgumentException("La membresia no puede ser nula.");
        }
        this.membresia = membresia;
    }

    public ObjetivoUsuario getObjetivoActual() {
        return objetivoActual;
    }

    public void setObjetivoActual(ObjetivoUsuario objetivoActual) {
        if (objetivoActual == null) {
            throw new IllegalArgumentException("El objetivo actual no puede ser nulo.");
        }
        this.objetivoActual = objetivoActual;
    }

    public Rutina getRutinaActual() {
        return rutinaActual;
    }

    public void setRutinaActual(Rutina rutinaActual) {
        this.rutinaActual = rutinaActual;
    }

    public String getDiaActualRegistrado() {
        return diaActualRegistrado;
    }

    public void setDiaActualRegistrado(String diaActualRegistrado) {
        if (diaActualRegistrado == null || diaActualRegistrado.trim().isEmpty()) {
            throw new IllegalArgumentException("El dia actual no puede estar vacio.");
        }

        String dia = diaActualRegistrado.trim().toUpperCase();

        if (!dia.equals("LUNES") &&
                !dia.equals("MARTES") &&
                !dia.equals("MIERCOLES") &&
                !dia.equals("JUEVES") &&
                !dia.equals("VIERNES") &&
                !dia.equals("SABADO") &&
                !dia.equals("DOMINGO")) {
            throw new IllegalArgumentException("El dia actual ingresado no es valido.");
        }

        this.diaActualRegistrado = dia;
    }

    public LocalDate getFechaActualRegistrada() {
        return fechaActualRegistrada;
    }

    public void setFechaActualRegistrada(LocalDate fechaActualRegistrada, String diaSemana) {
        if (fechaActualRegistrada == null) {
            throw new IllegalArgumentException("La fecha actual no puede ser nula.");
        }
        setDiaActualRegistrado(diaSemana);
        this.fechaActualRegistrada = fechaActualRegistrada;
    }

    public ArrayList<String> getDiasDeEntrenamientoSeleccionados() {
        return diasDeEntrenamientoSeleccionados;
    }

    public void agregarDiaDeEntrenamientoSeleccionado(String dia) {
        if (dia == null || dia.trim().isEmpty()) {
            throw new IllegalArgumentException("El dia de entrenamiento no puede estar vacio.");
        }

        String diaMayus = dia.trim().toUpperCase();

        if (!diaMayus.equals("LUNES") &&
                !diaMayus.equals("MARTES") &&
                !diaMayus.equals("MIERCOLES") &&
                !diaMayus.equals("JUEVES") &&
                !diaMayus.equals("VIERNES") &&
                !diaMayus.equals("SABADO") &&
                !diaMayus.equals("DOMINGO")) {
            throw new IllegalArgumentException("El dia de entrenamiento no es valido.");
        }

        if (!diasDeEntrenamientoSeleccionados.contains(diaMayus)) {
            diasDeEntrenamientoSeleccionados.add(diaMayus);
        }
    }

    public void limpiarDiasDeEntrenamientoSeleccionados() {
        diasDeEntrenamientoSeleccionados.clear();
    }

    public boolean tieneRutinaActiva() {
        return rutinaActual != null;
    }

    @Override
    public String toString() {
        return "Nombre del usuario: " + nombreDelUsuario
                + "\nEmail: " + email
                + "\nObjetivo actual: " + objetivoActual
                + "\nTipo de membresia: " + membresia.getTipoDeMembresia()
                + "\nDias de entrenamiento: " + diasDeEntrenamientoSeleccionados;
    }
}