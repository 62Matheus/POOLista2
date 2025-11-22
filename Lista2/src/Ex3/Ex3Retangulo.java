package Ex3;
public class Ex3Retangulo extends Ex3Forma {

    protected float lado;
    protected float altura;

    public Ex3Retangulo(float lado, float altura) {
        this.lado = lado;
        this.altura = altura;
    }

    @Override
    public float calcularArea() {
        return lado * altura;
    }

    @Override
    public float calcularPerimetro() {
        return 2 * (lado + altura);
    }

    @Override
    public String toString() {
        return "Retângulo (lado=" + lado + ", altura=" + altura + ")";
    }
}
