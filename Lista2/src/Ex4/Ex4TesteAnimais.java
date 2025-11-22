package Ex4;
public class Ex4TesteAnimais {
    public static void main(String[] args) {

        Ex4Animal dog = new Ex4Cachorro("\nRex ", 5);
        Ex4Animal horse = new Ex4Cavalo("Pé de Pano", 7);
        Ex4Animal lazy = new Ex4Preguica("Mimosa", 3);

        dog.emitirSom();
        horse.emitirSom();
        lazy.emitirSom();

        System.out.println("\n--- EXAMINANDO NO VETERINÁRIO ---");
        Ex4Veterinario vet = new Ex4Veterinario();
        vet.examinar(dog);
        vet.examinar(horse);
        vet.examinar(lazy);

        Ex4Zoologico zoo = new Ex4Zoologico();
        zoo.colocarAnimal(0, dog);
        zoo.colocarAnimal(1, horse);
        zoo.colocarAnimal(2, lazy);
        zoo.colocarAnimal(3, new Ex4Cachorro("Bob", 2));
        zoo.colocarAnimal(4, new Ex4Cavalo("Trovão", 6));
        zoo.colocarAnimal(5, new Ex4Preguica("Lenta", 4));

        System.out.println("\n=== PERCORRENDO ZOOLÓGICO ===");
        zoo.percorrerJaulas();
    }
}