package Gymbro.modelo;

public class Coach {
    private String nombreDelCoach;
    private String especialidadDelCoach;
    private String email;
    private String contrasena;

    public Coach(String nombreDelCoach, String especialidadDelCoach) {
        this(nombreDelCoach, especialidadDelCoach, null, null);
    }

    public Coach(String nombreDelCoach, String especialidadDelCoach, String email, String contrasena) {
        setNombreDelCoach(nombreDelCoach);
        setEspecialidadDelCoach(especialidadDelCoach);
        setEmail(email);
        setContrasena(contrasena);
    }

    public String getNombreDelCoach() {
        return nombreDelCoach;
    }

    public void setNombreDelCoach(String nombreDelCoach) {
        if (nombreDelCoach == null || nombreDelCoach.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del coach no puede estar vacio.");
        }
        this.nombreDelCoach = nombreDelCoach.trim();
    }

    public String getEspecialidadDelCoach() {
        return especialidadDelCoach;
    }

    public void setEspecialidadDelCoach(String especialidadDelCoach) {
        if (especialidadDelCoach == null || especialidadDelCoach.trim().isEmpty()) {
            throw new IllegalArgumentException("La especialidad del coach no puede estar vacia.");
        }
        this.especialidadDelCoach = especialidadDelCoach.trim().toUpperCase();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            this.email = null;
            return;
        }

        String valor = email.trim().toLowerCase();
        if (!valor.matches("^[A-Za-z0-9._%+-]+@(gmail|hotmail)\\.com$")) {
            throw new IllegalArgumentException("El email del coach debe terminar en gmail.com o hotmail.com.");
        }
        this.email = valor;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        if (contrasena == null || contrasena.trim().isEmpty()) {
            this.contrasena = null;
            return;
        }
        this.contrasena = contrasena.trim();
    }

    public String generarSugerencia(Usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("El usuario no puede ser nulo.");
        }

        String objetivo = usuario.getObjetivoActual().toString();
        String condicion = usuario.getDatosFisicos().getCondicionEspecial();

        return "Coach " + nombreDelCoach
                + ": se recomienda una rutina orientada a "
                + objetivo
                + " tomando en cuenta la condicion especial: "
                + condicion + ".";
    }

    public String revisarRutina(Rutina rutina) {
        if (rutina == null) {
            throw new IllegalArgumentException("La rutina no puede ser nula.");
        }

        return "El coach ha revisado la rutina de tipo: " + rutina.getTipoDeRutina()
                + " y recomienda mantener una prioridad equilibrada en los ejercicios.";
    }

    @Override
    public String toString() {
        return "Nombre del coach: " + nombreDelCoach
                + "\nEspecialidad del coach: " + especialidadDelCoach
                + (email == null ? "" : "\nEmail: " + email);
    }
}