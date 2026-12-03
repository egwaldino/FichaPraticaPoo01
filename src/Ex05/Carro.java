package Ex05;

public class Carro {
    private String marca;
    private String modelo;
    private String cor;
    private String anoFabricado;

    public Carro(String marca, String modelo, String cor, String anoFabricado) {
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.anoFabricado = anoFabricado;
    }

    public void ligar() {
        System.out.println("O " + marca + " " + modelo + " " + cor + " está ligado..." );
    }
}
