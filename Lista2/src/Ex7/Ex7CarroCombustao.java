package Ex7;
public class Ex7CarroCombustao implements Ex7Veiculo {

    @Override
    public void acelerar() {
        System.out.println("\nCarro a combustão acelerando... VRUUUM!");
    }

    @Override
    public void frear() {
        System.out.println("Carro a combustão freando com sistema a disco.");
    }
}