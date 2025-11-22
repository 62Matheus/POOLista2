package Ex6;
public class Ex6PagBoleto implements Ex6Pagamento {

    @Override
    public void processar(double valor) {
        System.out.println("Gerando boleto no valor de: R$ " + valor);
    }
}