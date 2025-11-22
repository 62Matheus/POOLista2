package Ex2;
public class Ex2Vendedor extends Ex2Empregado {

    private double valorVendas;
    private int qntVendas;

    public Ex2Vendedor(String nome, int idade, String sexo,
                    double salario, String matricula,
                    double valorVendas, int qntVendas) {

        super(nome, idade, sexo, salario, matricula);
        this.valorVendas = valorVendas;
        this.qntVendas = qntVendas;
    }

    public double getValorVendas() { return valorVendas; }
    public void setValorVendas(double valorVendas) { this.valorVendas = valorVendas; }

    public int getQntVendas() { return qntVendas; }
    public void setQntVendas(int qntVendas) { this.qntVendas = qntVendas; }

    @Override
    public String toString() {
        return "Vendedor: " + getNome() +
                ", Salário: R$ " + getSalario() +
                ", Valor das Vendas: R$ " + valorVendas +
                ", Quantidade de Vendas: " + qntVendas;
    }
}
