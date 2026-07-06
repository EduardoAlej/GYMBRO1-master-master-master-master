package Gymbro.modelo;

public class DatosFisicos {
    private double peso;
    private double altura;
    private String genero;
    private String condicionEspecial;

    public DatosFisicos(double peso, double altura, String genero, String condicionEspecial) {
        setPeso(peso);
        setAltura(altura);
        setGenero(genero);
        setCondicionEspecial(condicionEspecial);
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        if (peso <= 0) {
            throw new IllegalArgumentException("El peso debe ser mayor a 0.");
        }
        this.peso = peso;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        if (altura <= 0) {
            throw new IllegalArgumentException("La altura debe ser mayor a 0.");
        }
        this.altura = altura;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        if (genero == null || genero.trim().isEmpty()) {
            throw new IllegalArgumentException("El genero no puede estar vacio.");
        }

        String valor = genero.trim().toUpperCase();

        if (!valor.equals("MASCULINO") &&
                !valor.equals("FEMENINO") &&
                !valor.equals("OTRO")) {
            throw new IllegalArgumentException("El genero debe ser MASCULINO, FEMENINO u OTRO.");
        }

        this.genero = valor;
    }

    public String getCondicionEspecial() {
        return condicionEspecial;
    }

    public void setCondicionEspecial(String condicionEspecial) {
        if (condicionEspecial == null || condicionEspecial.trim().isEmpty()) {
            this.condicionEspecial = "NINGUNA";
        } else {
            this.condicionEspecial = condicionEspecial.trim().toUpperCase();
        }
    }

    public double calcularIMC() {
        double alturaMetros = altura / 100.0;
        return peso / (alturaMetros * alturaMetros);
    }

    public String getClasificacionIMC() {
        double imc = calcularIMC();

        if (imc < 18.5) {
            return "BAJO PESO";
        } else if (imc < 25) {
            return "PESO NORMAL";
        } else if (imc < 30) {
            return "SOBREPESO";
        } else {
            return "OBESIDAD";
        }
    }

    @Override
    public String toString() {
        return "Peso: " + peso + " kg"
                + "\nAltura: " + altura + " cm"
                + "\nGenero: " + genero
                + "\nCondicion especial: " + condicionEspecial
                + "\nIMC: " + String.format("%.2f", calcularIMC())
                + "\nClasificacion IMC: " + getClasificacionIMC();
    }
}
