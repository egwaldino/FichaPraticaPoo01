package Ex01;

public class Pessoa {

    // Definir atributos
    private String nome;
    private int idade;
    private double altura;

    // Contrutor
    public Pessoa(String nome, int idade, double altura) {
        this.nome = nome;
        this.idade = idade;
        this.altura = altura;
    }

    // Metódos de acesso
    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public double getAltura() {
        return altura;
    }
}
