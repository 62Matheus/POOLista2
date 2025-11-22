package Ex4;
public abstract class Ex4Animal {

    protected String nome;
    protected int idade;

    public Ex4Animal(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public abstract void emitirSom();

    public void mover() {
        System.out.println(nome + " está se movendo...");
    }
}