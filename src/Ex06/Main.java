package Ex06;

public class Main {
    public static void main(String[] args) {
        Livro livro1 = new Livro("As Cartas de Robson", "Robson Carlos", "Terror", 207, "14488223");
        Livro livro2 = new Livro("As Aventuras de Penafiel", "Rafael Magalhães", "Aventura", 458, "22336655");

        livro1.exibirDetalhes();
        System.out.println("\n================================\n");
        livro2.exibirDetalhes();
    }
}
