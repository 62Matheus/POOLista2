package Ex1;
import java.util.ArrayList;
public class Ex1Restaurante {

    private ArrayList<Ex1Mesa> mesas;
    private double faturamento;

    public Ex1Restaurante() {
        mesas = new ArrayList<>();
        faturamento = 0;
    }

    public void adicionarMesa(Ex1Mesa m) {
        mesas.add(m);
    }

    public Ex1Mesa buscarMesa(int numero) {
        for (Ex1Mesa m : mesas) {
            if (m.getNumero() == numero) {
                return m;
            }
        }
        return null;
    }

    public void fecharMesa(int numero) {
        Ex1Mesa m = buscarMesa(numero);
        if (m != null) {
            faturamento += m.calcularTotal();
            mesas.remove(m);
            System.out.println("Mesa fechada! Valor somado ao faturamento.");
        } else {
            System.out.println("Mesa não encontrada!");
        }
    }

    public double getFaturamento() {
        return faturamento;
    }

    public void listarMesas() {
        if (mesas.isEmpty()) {
            System.out.println("Nenhuma mesa ocupada.");
        } else {
            for (Ex1Mesa m : mesas) {
                System.out.println(m);
            }
        }
    }
}
