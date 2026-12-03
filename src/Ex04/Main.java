package Ex04;

public class Main {
    public static void main(String[] args) {
        Circulo circulo1 = new Circulo("Amarelo", 6);
        Circulo circulo2 = new Circulo("Amarelo", 10);

        if (circulo1.calcularArea() > circulo2.calcularArea()) {
            System.out.println(circulo1.calcularArea());
            System.out.println(circulo1.calcularPerimetro());
        } else {
            System.out.println(circulo2.calcularArea());
            System.out.println(circulo2.calcularPerimetro());
        }
    }
}
