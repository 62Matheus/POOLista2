package Ex4;
public class Ex4Veterinario {

    public void examinar(Ex4Animal animal) {
        System.out.println("O veterinário está examinando " + animal.nome + "...");
        animal.emitirSom();
        System.out.println();
    }
}
