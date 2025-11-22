package Ex2;
public class Ex2Gerente extends Ex2Empregado {

    private String nomeGerencia;

    public Ex2Gerente(String nome, int idade, String sexo,
                   double salario, String matricula,
                   String nomeGerencia) {

        super(nome, idade, sexo, salario, matricula);
        this.nomeGerencia = nomeGerencia;
    }

    public String getNomeGerencia() { return nomeGerencia; }
    public void setNomeGerencia(String nomeGerencia) { this.nomeGerencia = nomeGerencia; }

    @Override
    public String toString() {
        return super.toString() +
                ", Matrícula: " + getMatricula() +
                ", Gerência: " + nomeGerencia +
                ", INSS: R$ " + valorInss();
    }
}
