package Ex3;
import java.util.ArrayList;
public class Ex3TesteFormas {
    public static void main(String[] args) {

        ArrayList<Ex3Forma> formas = new ArrayList<>();

        formas.add(new Ex3Retangulo(3, 5));
        formas.add(new Ex3Retangulo(2, 7));

        formas.add(new Ex3Circulo(4));
        formas.add(new Ex3Circulo(1.5f));

        formas.add(new Ex3Quadrado(4));
        formas.add(new Ex3Quadrado(10));

        for (Ex3Forma f : formas) {
            System.out.println(f.toString());
            System.out.println("Área: " + f.calcularArea());
            System.out.println("Perímetro: " + f.calcularPerimetro());
            System.out.println("------------------------------");
        }
    }
}
