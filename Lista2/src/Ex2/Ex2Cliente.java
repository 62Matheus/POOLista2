package Ex2;
public class Ex2Cliente extends Ex2Pessoa {

    private double valorDivida;
    private int anoNascim;

    public Ex2Cliente(String nome, int idade, String sexo,
                   double valorDivida, int anoNascim) {
        super(nome, idade, sexo);
        this.valorDivida = valorDivida;
        this.anoNascim = anoNascim;
    }

    public double getValorDivida() { return valorDivida; }
    public void setValorDivida(double valorDivida) { this.valorDivida = valorDivida; }

    public int getAnoNascim() { return anoNascim; }
    public void setAnoNascim(int anoNascim) { this.anoNascim = anoNascim; }

    @Override
    public String toString() {
        return super.toString() +
                ", Dívida: R$ " + valorDivida +
                ", Ano de Nascimento: " + anoNascim;
    }
}