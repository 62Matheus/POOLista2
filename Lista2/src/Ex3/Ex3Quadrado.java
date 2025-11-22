package Ex3;
public class Ex3Quadrado extends Ex3Retangulo {

    public Ex3Quadrado(float lado) {
        super(lado, lado);
    }

    @Override
    public String toString() {
        return "Quadrado (lado=" + lado + ")";
    }
}