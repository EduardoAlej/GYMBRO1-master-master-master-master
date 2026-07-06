package Gymbro.modelo;

public class Membresia {
    private String tipoDeMembresia;
    private double costo;
    private boolean accesoCoach;

    public Membresia(String tipoDeMembresia, double costo, boolean accesoCoach) {
        setTipoDeMembresia(tipoDeMembresia);
        setCosto(costo);
        this.accesoCoach = accesoCoach;
    }

    public String getTipoDeMembresia() {
        return tipoDeMembresia;
    }

    public void setTipoDeMembresia(String tipoDeMembresia) {
        if (tipoDeMembresia == null || tipoDeMembresia.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de membresia no puede estar vacio.");
        }

        String valor = tipoDeMembresia.trim().toUpperCase();

        if (!valor.equals("GRATIS") && !valor.equals("PREMIUM")) {
            throw new IllegalArgumentException("El tipo de membresia debe ser GRATIS o PREMIUM.");
        }

        this.tipoDeMembresia = valor;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        if (costo < 0) {
            throw new IllegalArgumentException("El costo no puede ser negativo.");
        }
        this.costo = costo;
    }

    public boolean isAccesoCoach() {
        return accesoCoach;
    }

    public void setAccesoCoach(boolean accesoCoach) {
        this.accesoCoach = accesoCoach;
    }

    public boolean esPremium() {
        return tipoDeMembresia.equals("PREMIUM");
    }

    @Override
    public String toString() {
        return "Tipo de membresia: " + tipoDeMembresia
                + "\nCosto: $" + costo
                + "\nAcceso a coach: " + (accesoCoach ? "SI" : "NO");
    }
}