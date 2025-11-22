package Ex7;
import java.util.ArrayList;
public class Ex7Principal {
    public static void main(String[] args) {

        ArrayList<Ex7Veiculo> lista = new ArrayList<>();

        lista.add(new Ex7CarroCombustao());
        lista.add(new Ex7CarroEletrico());
        lista.add(new Ex7CarroCombustao());
        lista.add(new Ex7CarroEletrico());

        for (Ex7Veiculo v : lista) {
            v.acelerar();
            v.frear();

            if (v instanceof Ex7CarroEletrico) {
                Ex7Eletrico e = (Ex7CarroEletrico) v;
                e.carregarBateria(50);
            }

            System.out.println("------");
        }
    }
}
