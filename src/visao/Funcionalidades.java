package visao;

import java.util.Scanner;

public class Funcionalidades {
    public static void get(){
        Scanner javain = new Scanner(System.in);
        ClienteVisao clienteVisao = new ClienteVisao();
        int opcao;

        do{
            Menu.imprimir();
            opcao = javain.nextInt();
            switch (opcao){
                case 1:
                    clienteVisao.cadastrarCliente();
                    break;
                case 2:
                    clienteVisao.buscarPorId();
                    break;
                case 3:
                    clienteVisao.buscarClientePorNome();
                    break;
                case 4:
                    clienteVisao.atualizaCliente();
                    break;
                case 5:
                    clienteVisao.deletarCliente();
                    break;
                case 6:
                    clienteVisao.listarClientes();
                case 0:
                    System.out.println("Sair");
                    break;
                default:
                    System.out.println("Opção invalida");
            }

        } while (opcao != 0);
    }
}
