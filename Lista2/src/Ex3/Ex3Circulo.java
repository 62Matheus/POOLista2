package Ex3;
public class Ex3Circulo extends Ex3Forma {

    private float raio;

    public Ex3Circulo(float raio) {
        this.raio = raio;
    }

    @Override
    public float calcularArea() {
        return (float)(Math.PI * raio * raio);
    }

    @Override
    public float calcularPerimetro() {
        return (float)(2 * Math.PI * raio);
    }

    @Override
    public String toString() {
        return "Círculo (raio=" + raio + ")";
    }
}