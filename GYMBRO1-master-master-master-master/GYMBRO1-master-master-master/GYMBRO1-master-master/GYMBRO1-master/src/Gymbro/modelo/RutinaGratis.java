package Gymbro.modelo;

public class RutinaGratis extends Rutina{
    public RutinaGratis() {
        super("GRATIS");
    }
    @Override
    public void generarRutinaBase() {
        limpiarEjerciciosDelDia();

        int variante = versionDeRutina % 4;
        if (variante == 0) {
            agregarEjercicioDelDia(new Ejercicio("Zancadas",
                    "FUERZA", 3, 12, "FACIL",
                    "PIERNA", "MEDIA", "NINGUNA"));
            agregarEjercicioDelDia(new Ejercicio("Plancha",
                    "FUERZA", 3, 30, "FACIL",
                    "ABDOMEN", "MEDIA", "NINGUNA"));
            agregarEjercicioDelDia(new Ejercicio("Bicicleta estática suave",
                    "CARDIO", 3, 15, "FACIL",
                    "CARDIO", "MEDIA", "NINGUNA"));
        } else if (variante == 1) {
            agregarEjercicioDelDia(new Ejercicio("Sentadillas",
                    "FUERZA", 3, 12, "FACIL",
                    "PIERNA", "MEDIA", "NINGUNA"));
            agregarEjercicioDelDia(new Ejercicio("Flexiones",
                    "FUERZA", 3, 10, "FACIL",
                    "PECHO", "MEDIA", "NINGUNA"));
            agregarEjercicioDelDia(new Ejercicio("Caminata",
                    "CARDIO", 3, 15, "FACIL",
                    "CARDIO", "MEDIA", "NINGUNA"));
        } else if (variante == 2) {
            agregarEjercicioDelDia(new Ejercicio("Puente de gluteos",
                    "FUERZA", 3, 14, "FACIL",
                    "PIERNA", "MEDIA", "NINGUNA"));
            agregarEjercicioDelDia(new Ejercicio("Abdominales cortos",
                    "FUERZA", 3, 20, "FACIL",
                    "ABDOMEN", "MEDIA", "NINGUNA"));
            agregarEjercicioDelDia(new Ejercicio("Marcha en sitio",
                    "CARDIO", 3, 18, "FACIL",
                    "CARDIO", "MEDIA", "NINGUNA"));
        } else {
            agregarEjercicioDelDia(new Ejercicio("Step ups",
                    "FUERZA", 3, 12, "FACIL",
                    "PIERNA", "MEDIA", "NINGUNA"));
            agregarEjercicioDelDia(new Ejercicio("Plancha lateral",
                    "FUERZA", 3, 20, "FACIL",
                    "ABDOMEN", "MEDIA", "NINGUNA"));
            agregarEjercicioDelDia(new Ejercicio("Saltos suaves",
                    "CARDIO", 3, 16, "FACIL",
                    "CARDIO", "MEDIA", "NINGUNA"));
        }
    }
    public void crearRutinaManual(Ejercicio ejercicio) {
        if (ejercicio == null) {
            throw new IllegalArgumentException("El ejercicio no puede ser nulo.");
        }
        agregarEjercicioDelDia(ejercicio);
    }
    @Override
    public String generarResumenDeAsistencia() {
        return "RUTINA GRATIS\n" + super.generarResumenDeAsistencia();
    }
}
