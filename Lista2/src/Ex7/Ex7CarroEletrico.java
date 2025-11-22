package Ex7;
public class Ex7CarroEletrico implements Ex7Veiculo, Ex7Eletrico {

    @Override
    public void acelerar() {
        System.out.println("Carro elétrico acelerando silenciosamente... ZZZZZ!");
    }

    @Override
    public void frear() {
        System.out.println("Carro elétrico freando com recuperação de energia.");
    }

    @Override
    public void carregarBateria(int porcentagem) {
        System.out.println("Carregando bateria: " + porcentagem + "% concluído.");
    }
}