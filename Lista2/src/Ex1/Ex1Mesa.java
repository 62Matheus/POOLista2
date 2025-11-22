package Ex1;
import java.util.ArrayList;
public class Ex1Mesa {

    private int numero;
    private String cliente;
    private ArrayList<Ex1Pedido> pedidos;

    public Ex1Mesa(int numero, String cliente) {
        this.numero = numero;
        this.cliente = cliente;
        this.pedidos = new ArrayList<>();
    }

    public int getNumero() {
        return numero;
    }

    public String getCliente() {
        return cliente;
    }

    public void adicionarPedido(Ex1Pedido p) {
        pedidos.add(p);
    }

    public double calcularTotal() {
        double soma = 0;
        for (Ex1Pedido p : pedidos) {
            soma += p.getValor();
        }
        return soma;
    }

    @Override
    public String toString() {
        return "Mesa " + numero + " - Cliente: " + cliente + " - Total parcial: R$ " + calcularTotal();
    }
}