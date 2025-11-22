package Ex5;
public class Ex5Email implements Ex5Mensagem {

    @Override
    public void enviar(String texto) {
        System.out.println("\nEnviando e-mail: " + texto);
    }
}
