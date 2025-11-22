package Ex1;
import java.util.Scanner;
public class Ex1PrincipalRestaurante {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Ex1Restaurante r = new Ex1Restaurante();
        int opc;

        do {
            System.out.println("\n=== MENU RESTAURANTE ===");
            System.out.println("1 - Adicionar nova mesa");
            System.out.println("2 - Adicionar pedido a uma mesa");
            System.out.println("3 - Fechar mesa");
            System.out.println("4 - Listar mesas ocupadas");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opc = sc.nextInt();
            sc.nextLine();

            switch (opc) {
                case 1:
                    System.out.print("Número da mesa: ");
                    int num = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nome do cliente: ");
                    String nome = sc.nextLine();
                    r.adicionarMesa(new Ex1Mesa(num, nome));
                    break;

                case 2:
                    System.out.print("Número da mesa: ");
                    int n = sc.nextInt();
                    sc.nextLine();
                    Ex1Mesa m = r.buscarMesa(n);

                    if (m != null) {
                        System.out.print("Nome do produto: ");
                        String prod = sc.nextLine();
                        System.out.print("Valor: ");
                        double valor = sc.nextDouble();
                        sc.nextLine();

                        m.adicionarPedido(new Ex1Pedido(prod, valor));
                        System.out.println("Pedido adicionado!");
                    } else {
                        System.out.println("Mesa não encontrada!");
                    }
                    break;

                case 3:
                    System.out.print("Número da mesa para fechar: ");
                    int fechar = sc.nextInt();
                    sc.nextLine();
                    r.fecharMesa(fechar);
                    break;

                case 4:
                    r.listarMesas();
                    break;

                case 0:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opc != 0);

        System.out.println("Faturamento total do dia: R$ " + r.getFaturamento());
        sc.close();
    }
}