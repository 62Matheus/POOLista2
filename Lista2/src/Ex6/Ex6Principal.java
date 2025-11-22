package Ex6;
import java.util.ArrayList;
public class Ex6Principal {
    public static void main(String[] args) {

        ArrayList<Ex6Pagamento> pagamentos = new ArrayList<>();

        pagamentos.add(new Ex6PagCarCred());
        pagamentos.add(new Ex6PagBoleto());
        pagamentos.add(new Ex6PagCarCred());
        pagamentos.add(new Ex6PagBoleto());

        double[] valores = {150.0, 299.90, 50.0, 1200.0};

        for (int i = 0; i < pagamentos.size(); i++) {
            pagamentos.get(i).processar(valores[i]);
        }
    }
}
