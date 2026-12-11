package visao;

import controle.ClienteControle;
import modelo.Cliente;

import java.sql.SQLException;
import java.util.Scanner;

public class ClienteVisao {
    Scanner javaIn = new Scanner(System.in);
    private ClienteControle controle = new ClienteControle();

    public void cadastrarCliente(){
        System.out.println("Cadastrar Clientes: ");
        System.out.println("Digite o nome: ");
        String nome = javaIn.nextLine();
        System.out.println("Digite o email: ");
        String email = javaIn.nextLine();
        System.out.println("Digite o cnpj: ");
        String cnpj = javaIn.nextLine();

        try{
            this.controle.cadastrarCliente(nome, email, cnpj);
        } catch (SQLException e){
            System.out.println("Erro ao salvar cliente: " + e.getMessage());
        }
    }

    public void buscarPorId(){
        System.out.println("Exibir cliente: ");
        System.out.println("Digite o id do cliente: ");
        int id = javaIn.nextInt();

        try{
            Cliente cliente = this.controle.buscarPorId(id);
            System.out.println("ID      |     NOME     |   CNPJ");
            System.out.println(cliente.getId() +" | " + cliente.getNome() + " | " + cliente.getCnpj());
        } catch (SQLException e){
            System.out.println("Erro ao buscar o cliente por id: " + e.getMessage());
        }
    }

    public void buscarClientePorNome(){
        System.out.println("Exibir cliente: ");
        System.out.println("Digite o nome do cliente: ");
        String nome = javaIn.nextLine();

        try{
            Cliente cliente = this.controle.buscarPorNome(nome);
            System.out.println("ID      |     NOME     |   CNPJ");
            System.out.println(cliente.getId() +" | " + cliente.getNome() + " | " + cliente.getCnpj());
        } catch (SQLException e){
            System.out.println("Erro ao buscar o cliente por nome: " + e.getMessage());
        }
    }

    public void atualizaCliente(){
        try {

            System.out.println("Editar cliente: ");
            System.out.println("Digite o id do cliente: ");
            int id = javaIn.nextInt();
            javaIn.nextLine();

            Cliente cliente = this.controle.buscarPorId(id);
            System.out.println("ID encontrado: " + cliente.getId());

            if(cliente != null){
                System.out.println("Digite o novo nome: ");
                String nomePEditar = javaIn.nextLine();
                System.out.println("Digite o novo email: ");
                String emailPEditar = javaIn.nextLine();
                System.out.println("Digite o novo CNPJ: ");
                String cnpjPEditar = javaIn.nextLine();

                cliente.setNome(nomePEditar);
                cliente.setEmail(emailPEditar);
                cliente.setCnpj(cnpjPEditar);

                this.controle.atualizarCliente(cliente);

            } else {
                System.out.println("Cliente não encontrado.");
            }

        }catch (SQLException e){
            System.out.println("Erro ao atualizar cliente: " + e.getMessage());
        }
    }

    public void deletarCliente(){
        try{
            System.out.println("Excluir produto: ");
            System.out.println("Digite o id do cliente: ");
            int id = javaIn.nextInt();
            javaIn.nextLine();
            controle.deletarCliente(id);
        } catch (SQLException e){
            System.out.println("Erro ao deletar cliente: " + e.getMessage());
        }
    }

    public void listarClientes(){
        try {
            System.out.println("Listar Clientes");
            var clientes = this.controle.listarClientes();
            for (Cliente cliente : clientes){
                System.out.println("Id: "+ cliente.getId());
                System.out.println("Nome: "+ cliente.getNome());
                System.out.println("Email: " + cliente.getEmail());
                System.out.println("Cnpj: "+ cliente.getCnpj());
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar clientes: "+e.getMessage());
        }
    }
}
