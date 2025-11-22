package Ex2;
public class Ex2Teste {
    public static void main(String[] args) {

        Ex2Cliente c = new Ex2Cliente("Maria", 30, "F", 1500.0, 1994);
        System.out.println(c);

        Ex2Gerente g = new Ex2Gerente("Carlos", 45, "M", 8000.0,
                "G123", "Administração");
        System.out.println(g);

        Ex2Vendedor v = new Ex2Vendedor("João", 28, "M",
                2500.0, "V456", 60000.0, 120);
        System.out.println(v);
    }
}