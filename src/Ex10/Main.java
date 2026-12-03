package Ex10;

public class Main {
    public static void main(String[] args) {

        // Instanciar 3 contas
        ContaBancaria contaBancaria1 = new ContaBancaria("12345", "Robson");
        ContaBancaria contaBancaria2 = new ContaBancaria("67890", "Rafael");
        ContaBancaria contaBancaria3 = new ContaBancaria("54321", "Carlos");

        System.out.println("*************** DEPOSITOS ***************");
        contaBancaria1.depositar(100);

        System.out.println("\n****************************************");
        contaBancaria2.depositar(150);

        System.out.println("\n****************************************");
        contaBancaria3.depositar(200);

        System.out.println("\n************ LEVANTAMENTOS ************");
        // Levantamento válido
        contaBancaria1.levantar(50);

        System.out.println("\n****************************************");
        // Levantamento Inválido
        contaBancaria2.levantar(300);

        System.out.println("\n************ TRANFERENCIAS ************");
        // Transferencia Válida
        contaBancaria1.transferenccia(50, contaBancaria2);

        System.out.println("\n****************************************");
        // Transferencia Inválida
        contaBancaria1.transferenccia(100, contaBancaria3);
    }
}
