public class Circulo {
    private double raio;

    //Construtores
    public Circulo() {
        super();
    }

    public Circulo(double raio) {
        this.raio = raio;
    }

    //Getters e Setters
    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        this.raio = raio;
    }

    //Métodos
    public double calcularArea() {
        return Math.PI * Math.pow(raio, 2);
    }

    public double calcularPerimetro() {
        return 2 * Math.PI * raio;
    }

    public double calcularComprimento() {
        return 2 * Math.PI * raio;
    }
}
