package controle;

import Dao.ClienteDao;
import modelo.Cliente;

import java.lang.ref.Cleaner;
import java.sql.SQLException;
import java.util.List;

public class ClienteControle {

    public void cadastrarCliente(String nome, String email, String cnpj) throws SQLException {
        ClienteDao dao = new ClienteDao();
        Cliente cliente = new Cliente(nome, email, cnpj);
        dao.salvar(cliente);
    }

    public Cliente buscarPorId(int id) throws SQLException{
        ClienteDao dao = new ClienteDao();
        Cliente cliente = dao.buscarId(id);
        return cliente;
    }

    public Cliente buscarPorNome(String nome) throws SQLException{
        ClienteDao dao = new ClienteDao();
        Cliente cliente = dao.buscarNome(nome);
        return cliente;
    }

    public void atualizarCliente(Cliente cliente) throws SQLException{
        ClienteDao dao = new ClienteDao();
        dao.atualizar(cliente);
    }

    public void deletarCliente(int id) throws  SQLException{
        ClienteDao dao = new ClienteDao();
        dao.deletar(id);
    }

    public List<Cliente> listarClientes() throws SQLException{
        ClienteDao dao = new ClienteDao();
        return dao.listar();
    }
}
