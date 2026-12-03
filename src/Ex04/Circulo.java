package Ex04;

import Ex03.Retangulo;

public class Circulo {
    private String cor;
    private double raio;

    public Circulo(String cor, double raio) {
        this.cor = cor;
        this.raio = raio;
    }

    public double calcularArea() {
        return 3.14 * (raio * raio);
    }

    public double calcularPerimetro() {
        return 2 * 3.14 * raio;
    }

}
