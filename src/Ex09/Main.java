package Ex09;

import static UtilidadesEgwaldino.FrontEnd.h1;

public class Main {
    public static void main(String[] args) {
        Funcionario funcionario1 = new Funcionario("Egwaldino Cassuente", "ecassuente@gmail.com", "Cyber Segurança", 6000);

        h1("DADOS");
        System.out.println("NOME: " + funcionario1.getNome());
        System.out.println("EMAIL: " + funcionario1.getEmail());
        System.out.println("DEPARTAMENTO: " + funcionario1.getDepartamento());
        System.out.println("SALARIO: " + funcionario1.getSalario());

        funcionario1.aumentarSalario(50);

        h1("DADOS");
        System.out.println("NOME: " + funcionario1.getNome());
        System.out.println("EMAIL: " + funcionario1.getEmail());
        System.out.println("DEPARTAMENTO: " + funcionario1.getDepartamento());
        System.out.println("SALARIO: " + funcionario1.getSalario());
    }
}
