package Ex07;

public class Main {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno("Carlos Fontes", 30, "carlitos@gmail.com", "Software Developer", 15);
        Aluno aluno2 = new Aluno("Cristiano Ronaldo", 20, "cr7@gmail.com", "Marketing Digital", 7.5);

        System.out.println("Idade + 1: " + aluno1.felizAniversario());
        System.out.println("Situação do aluno: " + aluno1.isSituacaoAprovado());
        System.out.println("\n===============================\n");
        System.out.println("Idade + 1: " + aluno2.felizAniversario());
        System.out.println("Situação do aluno: " + aluno2.isSituacaoAprovado());
    }
}
