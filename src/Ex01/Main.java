package Ex01;

import Ex01.Pessoa;

public class Main {
    public static void main(String[] args) {

        Pessoa pessoa1 = new Pessoa("Joaquim", 30, 1.7);
        Pessoa pessoa2 = new Pessoa("Robson", 29, 1.6);

        System.out.println(pessoa1.getNome());
        System.out.println(pessoa1.getIdade());
        System.out.println(pessoa1.getAltura());

        System.out.println("===================================");

        System.out.println(pessoa2.getNome());
        System.out.println(pessoa2.getIdade());
        System.out.println(pessoa2.getAltura());
    }
}
