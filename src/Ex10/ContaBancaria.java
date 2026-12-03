package Ex10;

public class ContaBancaria {
    private String iban;
    private String titular;
    private double saldo = 0;

    public ContaBancaria(String iban, String titular) {
        this.iban = iban;
        this.titular = titular;
    }

    public void depositar(double valor) {
        this.saldo += valor;
        System.out.println(valor + "€ depositados na conta  12345");
    }

    public void levantar(double valor) {
        this.saldo -= valor;

        if(this.saldo > valor) {
            System.out.println(valor + "€ levantados da conta  12345");
        } else {
            System.out.println("Saldo insuficiente na conta 12345. Levantamento de " + valor + "€ foi recusado");
        }
    }
}
