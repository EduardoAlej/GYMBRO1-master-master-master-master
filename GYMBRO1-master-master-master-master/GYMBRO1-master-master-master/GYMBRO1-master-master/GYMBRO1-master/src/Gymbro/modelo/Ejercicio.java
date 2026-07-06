package Gymbro.modelo;

public class Ejercicio {
    private String nombreDelEjercicio;
    private String tipoDeEjercicio;
    private int series;
    private int repeticiones;
    private String nivelDelEjercicio;
    private String especializacion;
    private String prioridad;
    private String restriccion;

    public Ejercicio(String nombreDelEjercicio, String tipoDeEjercicio, int series,
                     int repeticiones, String nivelDelEjercicio,
                     String especializacion, String prioridad, String restriccion) {
        setNombreDelEjercicio(nombreDelEjercicio);
        setTipoDeEjercicio(tipoDeEjercicio);
        setSeries(series);
        setRepeticiones(repeticiones);
        setNivelDelEjercicio(nivelDelEjercicio);
        setEspecializacion(especializacion);
        setPrioridad(prioridad);
        setRestriccion(restriccion);
    }

    public String getNombreDelEjercicio() {
        return nombreDelEjercicio;
    }

    public void setNombreDelEjercicio(String nombreDelEjercicio) {
        if (nombreDelEjercicio == null || nombreDelEjercicio.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del ejercicio no puede estar vacio.");
        }
        this.nombreDelEjercicio = nombreDelEjercicio.trim();
    }

    public String getTipoDeEjercicio() {
        return tipoDeEjercicio;
    }

    public void setTipoDeEjercicio(String tipoDeEjercicio) {
        if (tipoDeEjercicio == null || tipoDeEjercicio.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de ejercicio no puede estar vacio.");
        }

        String tipo = tipoDeEjercicio.trim().toUpperCase();

        if (!tipo.equals("FUERZA") &&
                !tipo.equals("CARDIO") &&
                !tipo.equals("MAQUINA") &&
                !tipo.equals("MOVILIDAD")) {
            throw new IllegalArgumentException("El tipo de ejercicio debe ser FUERZA, CARDIO, MAQUINA o MOVILIDAD.");
        }

        this.tipoDeEjercicio = tipo;
    }

    public int getSeries() {
        return series;
    }

    public void setSeries(int series) {
        if (series <= 0) {
            throw new IllegalArgumentException("Las series deben ser mayores a 0.");
        }
        this.series = series;
    }

    public int getRepeticiones() {
        return repeticiones;
    }

    public void setRepeticiones(int repeticiones) {
        if (repeticiones <= 0) {
            throw new IllegalArgumentException("Las repeticiones deben ser mayores a 0.");
        }
        this.repeticiones = repeticiones;
    }

    public String getNivelDelEjercicio() {
        return nivelDelEjercicio;
    }

    public void setNivelDelEjercicio(String nivelDelEjercicio) {
        if (nivelDelEjercicio == null || nivelDelEjercicio.trim().isEmpty()) {
            throw new IllegalArgumentException("El nivel del ejercicio no puede estar vacio.");
        }

        String nivel = nivelDelEjercicio.trim().toUpperCase();

        if (!nivel.equals("FACIL") &&
                !nivel.equals("MEDIO") &&
                !nivel.equals("DIFICIL")) {
            throw new IllegalArgumentException("El nivel del ejercicio debe ser FACIL, MEDIO o DIFICIL.");
        }

        this.nivelDelEjercicio = nivel;
    }

    public String getEspecializacion() {
        return especializacion;
    }

    public void setEspecializacion(String especializacion) {
        if (especializacion == null || especializacion.trim().isEmpty()) {
            throw new IllegalArgumentException("La especializacion no puede estar vacia.");
        }
        this.especializacion = especializacion.trim().toUpperCase();
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        if (prioridad == null || prioridad.trim().isEmpty()) {
            throw new IllegalArgumentException("La prioridad no puede estar vacia.");
        }

        String valor = prioridad.trim().toUpperCase();

        if (!valor.equals("ALTA") &&
                !valor.equals("MEDIA") &&
                !valor.equals("BAJA")) {
            throw new IllegalArgumentException("La prioridad debe ser ALTA, MEDIA o BAJA.");
        }

        this.prioridad = valor;
    }

    public String getRestriccion() {
        return restriccion;
    }

    public void setRestriccion(String restriccion) {
        if (restriccion == null || restriccion.trim().isEmpty()) {
            throw new IllegalArgumentException("La restriccion no puede estar vacia.");
        }
        this.restriccion = restriccion.trim().toUpperCase();
    }

    @Override
    public String toString() {
        return "Nombre del ejercicio: " + nombreDelEjercicio
                + "\nTipo de ejercicio: " + tipoDeEjercicio
                + "\nSeries: " + series
                + "\nRepeticiones: " + repeticiones
                + "\nNivel del ejercicio: " + nivelDelEjercicio
                + "\nEspecializacion: " + especializacion
                + "\nPrioridad: " + prioridad
                + "\nRestriccion: " + restriccion;
    }
}