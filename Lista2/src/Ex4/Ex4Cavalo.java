package Ex4;
public class Ex4Cavalo extends Ex4Animal {

    public Ex4Cavalo(String nome, int idade) {
        super(nome, idade);
    }

    @Override
    public void emitirSom() {
        System.out.println(nome + " diz: Hiin in!");
    }

    public void correr() {
        System.out.println(nome + " está trotando!");
    }
}
