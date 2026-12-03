package Ex03;

public class Retangulo {
    private String cor;
    private double altura;
    private double largura;

    public Retangulo(String cor, double altura, double largura) {
        this.cor = cor;
        this.altura = altura;
        this.largura = largura;
    }

    public double carcularArea() {
        return this.altura * this.largura;
    }

    public double calcularPerimetro() {
        return (this.altura + this.largura) * 2;
    }
}
