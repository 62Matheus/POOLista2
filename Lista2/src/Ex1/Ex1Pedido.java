package Ex1;
public class Ex1Pedido {

    private String nome;
    private double valor;

    public Ex1Pedido(String nome, double valor) {
        this.nome = nome;
        this.valor = valor;
    }

    public String getNome() {
        return nome;
    }

    public double getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return nome + " - R$ " + valor;
    }
}