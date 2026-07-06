package Gymbro.logica;

import Gymbro.modelo.Membresia;

public class GestorMembresias {
    public Membresia crearMembresiaBasica() {
        return new Membresia("GRATIS",0.0, false);
    }
    public Membresia seleccionarMembresia(String tipoDeMembresia, String numeroDeTarjeta, String codigoDeSeguridad) throws Exception {
        if (tipoDeMembresia == null || tipoDeMembresia.trim().isEmpty()) {
            throw new Exception("El tipo de membresía no puede estar vacío");
        }
        String tipo = tipoDeMembresia.trim().toUpperCase();
        if (tipo.equals("GRATIS")) {
            return new Membresia("GRATIS", 0.0, false);
        } else
        if (tipo.equals("PREMIUM")) {
            if (numeroDeTarjeta == null || numeroDeTarjeta.trim().isEmpty()) {
                throw new Exception("El número de tarjeta no puede estar vacío para membresía PREMIUM");
            }
            if (codigoDeSeguridad == null || codigoDeSeguridad.trim().isEmpty()) {
                throw new Exception("El código de seguridad no puede estar vacío para membresía PREMIUM");
            }
            if (!soloNumeros(numeroDeTarjeta)) {
                throw new Exception("El número de tarjeta debe contener solo números");
            }
            if (!soloNumeros(codigoDeSeguridad)) {
                throw new Exception("El código de seguridad debe contener solo números");
            }
            if (numeroDeTarjeta.length() != 16) {
                throw new Exception("El número de tarjeta debe tener 16 dígitos");
            }
            if (codigoDeSeguridad.length() != 3) {
                throw new Exception("El código de seguridad debe tener 3 dígitos");
            }
            return new Membresia("PREMIUM", 15.0, true);
        }
        throw new Exception("La opción de membresía no es válida. Solo se permite 'BÁSICA' o 'PREMIUM'");
    }
    public boolean validarAccesoCoach(Membresia membresia) throws Exception {
        if (membresia == null) {
            throw new Exception("No existe membresía asignada");
        }
        return membresia.isAccesoCoach();
    }
    public String mostrarInformacionMembresia(Membresia membresia) throws Exception {
        if (membresia == null) {
            throw new Exception("No existe membresía asignada");
        }
        return "Tipo de Membresía: " + membresia.getTipoDeMembresia() +
                "\nCosto: " + membresia.getCosto() +
                "\nAcceso a Coach: " + (membresia.isAccesoCoach() ? "Sí" : "No");
    }
    private boolean soloNumeros(String texto) {
        for (int i = 0; i < texto.length(); i++) {
            if (!Character.isDigit(texto.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}
