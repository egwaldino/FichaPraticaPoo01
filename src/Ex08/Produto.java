package Ex08;

public class Produto {
    private String nome;
    private double preco;
    private int quantidadeStock = 0;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getQuantidadeStock() {
        return quantidadeStock;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public void adquirirStock(int i) {
        this.quantidadeStock += i;
        System.out.println("+-+-+ STOCK ADQUIRIDO +-+-+");
    }

    public void venderProduto(int quantidadeVendida) {
        if (this.quantidadeStock >= quantidadeVendida) {
            this.quantidadeStock -= quantidadeVendida;
            System.out.println("\n+-+-+ Sucesso +-+-+");
            System.out.println("Total da compra: " + (this.preco * quantidadeVendida) + "€");
        } else {
            System.out.println("\n+-+-+ Stock Insdisponível +-+-+");
        }
    }
}


