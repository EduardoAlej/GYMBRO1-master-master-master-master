package Gymbro.modelo;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.LinkedHashMap;

public abstract class Rutina {
    protected String tipoDeRutina;
    protected ArrayList<String> diasDeEntrenamiento;
    protected ArrayList<Ejercicio> ejerciciosDelDia;
    protected ArrayList<String> diasAsistidos;
    protected ArrayList<String> diasCumplidos;
    protected ArrayList<String> diasNoCumplidos;
    protected LinkedHashMap<String, RegistroAsistencia> registrosAsistencia;
    protected int versionDeRutina;

    public Rutina(String tipoDeRutina) {
        setTipoDeRutina(tipoDeRutina);
        this.diasDeEntrenamiento = new ArrayList<>();
        this.ejerciciosDelDia = new ArrayList<>();
        this.diasAsistidos = new ArrayList<>();
        this.diasCumplidos = new ArrayList<>();
        this.diasNoCumplidos = new ArrayList<>();
        this.registrosAsistencia = new LinkedHashMap<>();
        this.versionDeRutina = 1;
    }

    public String getTipoDeRutina() {
        return tipoDeRutina;
    }

    public void setTipoDeRutina(String tipoDeRutina) {
        if (tipoDeRutina == null || tipoDeRutina.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de rutina no puede estar vacio.");
        }
        this.tipoDeRutina = tipoDeRutina.trim().toUpperCase();
    }

    public ArrayList<String> getDiasDeEntrenamiento() {
        return diasDeEntrenamiento;
    }

    public ArrayList<Ejercicio> getEjerciciosDelDia() {
        return ejerciciosDelDia;
    }

    public ArrayList<String> getDiasAsistidos() {
        return diasAsistidos;
    }

    public ArrayList<String> getDiasCumplidos() {
        return diasCumplidos;
    }

    public ArrayList<String> getDiasNoCumplidos() {
        return diasNoCumplidos;
    }

    public int getVersionDeRutina() {
        return versionDeRutina;
    }

    public void setVersionDeRutina(int versionDeRutina) {
        if (versionDeRutina <= 0) {
            throw new IllegalArgumentException("La version de rutina debe ser mayor a 0.");
        }
        this.versionDeRutina = versionDeRutina;
    }

    public void agregarDiaDeEntrenamiento(String dia) {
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
            throw new IllegalArgumentException("El dia ingresado no es valido.");
        }

        if (!diasDeEntrenamiento.contains(diaMayus)) {
            diasDeEntrenamiento.add(diaMayus);
        }
    }

    public void agregarEjercicioDelDia(Ejercicio ejercicio) {
        if (ejercicio == null) {
            throw new IllegalArgumentException("El ejercicio no puede ser nulo.");
        }
        ejerciciosDelDia.add(ejercicio);
    }

    public void limpiarEjerciciosDelDia() {
        ejerciciosDelDia.clear();
    }

    public void registrarAsistencia(String dia) {
        registrarAsistencia(LocalDate.now(), dia);
    }

    public void registrarAsistencia(LocalDate fecha, String dia) {
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha de asistencia no puede ser nula.");
        }
        if (dia == null || dia.trim().isEmpty()) {
            throw new IllegalArgumentException("El dia de asistencia no puede estar vacio.");
        }

        String diaMayus = dia.trim().toUpperCase();

        if (!diasDeEntrenamiento.contains(diaMayus)) {
            throw new IllegalArgumentException("Ese dia no esta dentro de los dias de entrenamiento seleccionados.");
        }

        String diaReal = nombreDiaSemana(fecha.getDayOfWeek());
        if (!diaReal.equals(diaMayus)) {
            throw new IllegalArgumentException("El dia seleccionado no coincide con la fecha ingresada.");
        }

        actualizarDiasPendientesHasta(fecha);

        String clave = fecha.toString();
        RegistroAsistencia registroExistente = registrosAsistencia.get(clave);
        if (registroExistente != null) {
            if (registroExistente.isAsistio()) {
                throw new IllegalArgumentException("Ya existe una asistencia registrada para esa fecha.");
            }
            registroExistente.setAsistio(true);
            registroExistente.setCumplio(null);
            sincronizarListas();
            return;
        }

        registrosAsistencia.put(clave, new RegistroAsistencia(fecha, diaMayus));
        sincronizarListas();
    }

    public void registrarCumplimiento(String dia, boolean cumplio) {
        registrarCumplimiento(LocalDate.now(), cumplio);
    }

    public void registrarCumplimiento(LocalDate fecha, boolean cumplio) {
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha no puede ser nula.");
        }

        actualizarDiasPendientesHasta(fecha);

        String clave = fecha.toString();
        RegistroAsistencia registro = registrosAsistencia.get(clave);
        if (registro == null || !registro.isAsistio()) {
            throw new IllegalArgumentException("Primero debe registrar la asistencia de esa fecha.");
        }

        registro.setCumplio(cumplio);
        sincronizarListas();
    }

    public String generarResumenDeAsistencia() {
        LocalDate fechaCorte = obtenerFechaCorteResumen();
        actualizarDiasPendientesHasta(fechaCorte);

        ArrayList<String> diasAsistidosResumen = new ArrayList<>();
        ArrayList<String> diasNoAsistidosResumen = new ArrayList<>();
        ArrayList<String> diasCumplidosResumen = new ArrayList<>();
        ArrayList<String> diasNoCumplidosResumen = new ArrayList<>();

        for (RegistroAsistencia registro : registrosAsistencia.values()) {
            if (registro.getFecha().getYear() != fechaCorte.getYear()
                    || registro.getFecha().getMonthValue() != fechaCorte.getMonthValue()) {
                continue;
            }

            if (registro.isAsistio()) {
                diasAsistidosResumen.add(registro.descripcionCorta());
            } else {
                diasNoAsistidosResumen.add(registro.descripcionCorta());
            }

            if (Boolean.TRUE.equals(registro.getCumplio())) {
                diasCumplidosResumen.add(registro.descripcionCorta());
            } else {
                diasNoCumplidosResumen.add(registro.descripcionCorta());
            }
        }

        return "Dias asistidos (" + diasAsistidosResumen.size() + "): " + diasAsistidosResumen
                + "\nDias no asistidos (" + diasNoAsistidosResumen.size() + "): " + diasNoAsistidosResumen
                + "\nDias cumplidos (" + diasCumplidosResumen.size() + "): " + diasCumplidosResumen
                + "\nDias no cumplidos (" + diasNoCumplidosResumen.size() + "): " + diasNoCumplidosResumen;
    }

    public abstract void generarRutinaBase();

    private void sincronizarListas() {
        diasAsistidos.clear();
        diasCumplidos.clear();
        diasNoCumplidos.clear();

        for (RegistroAsistencia registro : registrosAsistencia.values()) {
            if (registro.isAsistio()) {
                if (!diasAsistidos.contains(registro.descripcionCorta())) {
                    diasAsistidos.add(registro.descripcionCorta());
                }
                if (Boolean.TRUE.equals(registro.getCumplio())) {
                    if (!diasCumplidos.contains(registro.descripcionCorta())) {
                        diasCumplidos.add(registro.descripcionCorta());
                    }
                } else if (!diasNoCumplidos.contains(registro.descripcionCorta())) {
                    diasNoCumplidos.add(registro.descripcionCorta());
                }
            } else {
                if (!diasNoCumplidos.contains(registro.descripcionCorta())) {
                    diasNoCumplidos.add(registro.descripcionCorta());
                }
            }
        }
    }

    private void actualizarDiasPendientesHasta(LocalDate fechaReferencia) {
        if (fechaReferencia == null || diasDeEntrenamiento.isEmpty()) {
            return;
        }

        LocalDate inicioMes = LocalDate.of(fechaReferencia.getYear(), fechaReferencia.getMonthValue(), 1);
        LocalDate fechaIteracion = inicioMes;

        while (!fechaIteracion.isAfter(fechaReferencia)) {
            String diaSemana = nombreDiaSemana(fechaIteracion.getDayOfWeek());
            if (diasDeEntrenamiento.contains(diaSemana)) {
                String clave = fechaIteracion.toString();
                if (!registrosAsistencia.containsKey(clave)) {
                    registrosAsistencia.put(clave, new RegistroAsistencia(fechaIteracion, diaSemana, false, false));
                }
            }
            fechaIteracion = fechaIteracion.plusDays(1);
        }
        sincronizarListas();
    }

    private LocalDate obtenerFechaCorteResumen() {
        if (registrosAsistencia.isEmpty()) {
            return LocalDate.now();
        }

        RegistroAsistencia ultimo = null;
        for (RegistroAsistencia registro : registrosAsistencia.values()) {
            ultimo = registro;
        }

        LocalDate fechaUltima = ultimo.getFecha();
        LocalDate hoy = LocalDate.now();

        if (fechaUltima.getYear() == hoy.getYear()
                && fechaUltima.getMonthValue() == hoy.getMonthValue()) {
            return hoy;
        }

        YearMonth yearMonth = YearMonth.of(fechaUltima.getYear(), fechaUltima.getMonthValue());
        return yearMonth.atEndOfMonth();
    }

    private String nombreDiaSemana(DayOfWeek dia) {
        switch (dia) {
            case MONDAY:
                return "LUNES";
            case TUESDAY:
                return "MARTES";
            case WEDNESDAY:
                return "MIERCOLES";
            case THURSDAY:
                return "JUEVES";
            case FRIDAY:
                return "VIERNES";
            case SATURDAY:
                return "SABADO";
            case SUNDAY:
                return "DOMINGO";
            default:
                throw new IllegalArgumentException("Dia de semana no valido.");
        }
    }
}