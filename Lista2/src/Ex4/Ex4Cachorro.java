package Ex4;
public class Ex4Cachorro extends Ex4Animal {

    public Ex4Cachorro(String nome, int idade) {
        super(nome, idade);
    }

    @Override
    public void emitirSom() {
        System.out.println(nome + "diz: Au au!");
    }

    public void correr() {
        System.out.println(nome + " está correndo!");
    }
}
