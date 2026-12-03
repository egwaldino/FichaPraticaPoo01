package Ex08;

public class Main {
    public static void main(String[] args) {
        Produto p1 = new Produto("Vinho Tinto", 52);
        Produto p2 = new Produto("Vinho Branco", 10);
        Produto p3 = new Produto("Vinho Rosé", 22);

        p1.adquirirStock(5);
        p2.adquirirStock(10);
        p3.adquirirStock(15);

        p1.venderProduto(4);
        p2.venderProduto(12);

        p1.setPreco(41);

        p1.venderProduto(1);

        System.out.println("\nVinho Tinto: " + p1.getQuantidadeStock() + " Unidades");
        System.out.println("Vinho Branco: " + p2.getQuantidadeStock() + " Unidades");
        System.out.println("Vinho Rosé: " + p3.getQuantidadeStock() + " Unidades");

    }
}
