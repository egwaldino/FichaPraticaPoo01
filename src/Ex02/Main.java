package Ex02;

import Ex01.Pessoa;

public class Main {
    public static void main(String[] args) {
        Edificio edificio1 = new Edificio("Rosa", "Rua Deolinda Roddrigues", "Porto", "Vermelho", 10, true);

        System.out.println(edificio1.getNome());
        System.out.println(edificio1.getRua());
        System.out.println(edificio1.getCidade());
        System.out.println(edificio1.getCorFachada());
        System.out.println(edificio1.getAndares());
        System.out.println(edificio1.isGaragem());

        System.out.println("\n========================================\n");

        edificio1.setCorFachada("Amarelo");

        System.out.println(edificio1.getNome());
        System.out.println(edificio1.getRua());
        System.out.println(edificio1.getCidade());
        System.out.println(edificio1.getCorFachada());
        System.out.println(edificio1.getAndares());
        System.out.println(edificio1.isGaragem());


        /*
         Na altura de criar a classe por não termos definido um
         metodo de acesso set para os demais atributos fora a cor da fachada,
         então isso bloqueia a sua alteração. Não sera permitido.
         */
        //edificio1.setNome("Trocar");

    }
}