package Ex4;
public class Ex4Preguica extends Ex4Animal {

    public Ex4Preguica(String nome, int idade) {
        super(nome, idade);
    }

    @Override
    public void emitirSom() {
        System.out.println(nome + " diz: Hmmm... (som de preguiça)");
    }

    public void subirArvore() {
        System.out.println(nome + " está subindo na árvore bem devagar...");
    }
}
