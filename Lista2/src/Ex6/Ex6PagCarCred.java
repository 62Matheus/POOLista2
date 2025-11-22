package Ex6;
public class Ex6PagCarCred implements Ex6Pagamento {

    @Override
    public void processar(double valor) {
        System.out.println("\nProcessando pagamento no cartão de crédito. Valor: R$ " + valor);
    }
}
