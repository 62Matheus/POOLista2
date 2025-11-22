package Ex4;
public class Ex4Zoologico {

    private Ex4Animal[] jaulas = new Ex4Animal[10];

    public void colocarAnimal(int pos, Ex4Animal animal) {
        if (pos >= 0 && pos < 10) {
            jaulas[pos] = animal;
        }
    }

    public void percorrerJaulas() {
        for (int i = 0; i < jaulas.length; i++) {
            Ex4Animal a = jaulas[i];
            System.out.println("\nJaula " + (i + 1) + ":");

            if (a != null) {
                a.emitirSom();

                if (a instanceof Ex4Cachorro) {
                    ((Ex4Cachorro) a).correr();
                } else if (a instanceof Ex4Cavalo) {
                    ((Ex4Cavalo) a).correr();
                } else if (a instanceof Ex4Preguica) {
                    ((Ex4Preguica) a).subirArvore();
                }
            }

            else {
                System.out.println("Vazia.");
            }
        }
    }
}
