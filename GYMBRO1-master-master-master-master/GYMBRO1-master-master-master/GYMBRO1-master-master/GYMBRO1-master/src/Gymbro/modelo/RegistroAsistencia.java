package Gymbro.modelo;

import java.time.LocalDate;

public class RegistroAsistencia {
    private final LocalDate fecha;
    private final String diaSemana;
    private boolean asistio;
    private Boolean cumplio;

    public RegistroAsistencia(LocalDate fecha, String diaSemana) {
        this(fecha, diaSemana, true, null);
    }

    public RegistroAsistencia(LocalDate fecha, String diaSemana, boolean asistio, Boolean cumplio) {
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha no puede ser nula.");
        }
        if (diaSemana == null || diaSemana.trim().isEmpty()) {
            throw new IllegalArgumentException("El dia de la semana no puede estar vacio.");
        }

        this.fecha = fecha;
        this.diaSemana = diaSemana.trim().toUpperCase();
        this.asistio = asistio;
        this.cumplio = cumplio;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public String getDiaSemana() {
        return diaSemana;
    }

    public boolean isAsistio() {
        return asistio;
    }

    public void setAsistio(boolean asistio) {
        this.asistio = asistio;
    }

    public Boolean getCumplio() {
        return cumplio;
    }

    public void setCumplio(Boolean cumplio) {
        this.cumplio = cumplio;
    }

    public String descripcionCorta() {
        return diaSemana + " " + fecha.getDayOfMonth() + "/" + fecha.getMonthValue();
    }

    @Override
    public String toString() {
        return descripcionCorta() + " - " + (asistio ? "ASISTIO" : "NO ASISTIO")
                + (cumplio == null ? "" : " - " + (cumplio ? "CUMPLIO" : "NO CUMPLIO"));
    }
}
