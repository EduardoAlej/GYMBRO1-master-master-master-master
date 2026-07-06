package Gymbro.logica;

import Gymbro.modelo.Ejercicio;
import Gymbro.modelo.Rutina;

import java.util.ArrayList;

public class AjustadorNivelRutina {

    public void ajustarRutinaPorNivel(Rutina rutina, String nivel) throws Exception {
        if (rutina == null) {
            throw new Exception("No existe una rutina para ajustar.");
        }

        if (nivel == null || nivel.trim().isEmpty()) {
            throw new Exception("Debe ingresar un nivel de rutina.");
        }

        String nivelMayus = nivel.trim().toUpperCase();

        if (!nivelMayus.equals("FACIL") &&
                !nivelMayus.equals("MEDIO") &&
                !nivelMayus.equals("DIFICIL")) {
            throw new Exception("El nivel debe ser FACIL, MEDIO o DIFICIL.");
        }

        for (Ejercicio ejercicio : rutina.getEjerciciosDelDia()) {
            ejercicio.setNivelDelEjercicio(nivelMayus);

            if (nivelMayus.equals("FACIL")) {
                ejercicio.setSeries(2);
                if (ejercicio.getRepeticiones() > 10) {
                    ejercicio.setRepeticiones(10);
                }
                if (ejercicio.getPrioridad().equals("ALTA")) {
                    ejercicio.setPrioridad("MEDIA");
                }

            } else if (nivelMayus.equals("MEDIO")) {
                ejercicio.setSeries(3);
                if (ejercicio.getRepeticiones() < 10) {
                    ejercicio.setRepeticiones(10);
                } else if (ejercicio.getRepeticiones() > 15) {
                    ejercicio.setRepeticiones(15);
                }

            } else if (nivelMayus.equals("DIFICIL")) {
                ejercicio.setSeries(4);
                if (ejercicio.getRepeticiones() < 12) {
                    ejercicio.setRepeticiones(12);
                }
                if (ejercicio.getPrioridad().equals("BAJA")) {
                    ejercicio.setPrioridad("MEDIA");
                }
            }
        }
    }

    public void ajustarRutinaPorRestriccion(Rutina rutina, String restriccion) throws Exception {
        if (rutina == null) {
            throw new Exception("No existe una rutina para ajustar por restriccion.");
        }

        if (restriccion == null || restriccion.trim().isEmpty()) {
            throw new Exception("Debe ingresar una restriccion valida.");
        }

        String restriccionMayus = restriccion.trim().toUpperCase();

        for (Ejercicio ejercicio : rutina.getEjerciciosDelDia()) {
            if (ejercicio.getRestriccion().equals(restriccionMayus)) {
                ejercicio.setNivelDelEjercicio("FACIL");
                ejercicio.setSeries(2);

                if (ejercicio.getRepeticiones() > 10) {
                    ejercicio.setRepeticiones(10);
                }

                ejercicio.setPrioridad("ALTA");
            }
        }
    }

    public void ajustarRutinaPorPrioridad(Rutina rutina, String prioridad) throws Exception {
        if (rutina == null) {
            throw new Exception("No existe una rutina para ajustar por prioridad.");
        }

        if (prioridad == null || prioridad.trim().isEmpty()) {
            throw new Exception("Debe ingresar una prioridad valida.");
        }

        String prioridadMayus = prioridad.trim().toUpperCase();

        if (!prioridadMayus.equals("ALTA") &&
                !prioridadMayus.equals("MEDIA") &&
                !prioridadMayus.equals("BAJA")) {
            throw new Exception("La prioridad debe ser ALTA, MEDIA o BAJA.");
        }

        for (Ejercicio ejercicio : rutina.getEjerciciosDelDia()) {
            ejercicio.setPrioridad(prioridadMayus);

            if (prioridadMayus.equals("ALTA")) {
                ejercicio.setSeries(ejercicio.getSeries() + 1);
            } else if (prioridadMayus.equals("BAJA")) {
                if (ejercicio.getSeries() > 1) {
                    ejercicio.setSeries(ejercicio.getSeries() - 1);
                }
            }
        }
    }
}