package Dao;

import modelo.Cliente;

import java.lang.ref.Cleaner;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ClienteDao extends DAOGenerico{
    public void salvar(Cliente cliente) throws SQLException{
        PreparedStatement stmtPessoa = null;
        ResultSet rsPessoa = null;

        String sqlPessoa = "insert into Pessoa(nome,email) values(?,?)";
        stmtPessoa = this.conexao.prepareStatement(sqlPessoa, Statement.RETURN_GENERATED_KEYS);
        stmtPessoa.setString(1, cliente.getNome());
        stmtPessoa.setString(2, cliente.getEmail());
        stmtPessoa.executeUpdate();
        rsPessoa = stmtPessoa.getGeneratedKeys();
        if (rsPessoa.next()) {
            ResultSet rsCliente = null;

            int id = rsPessoa.getInt(1);
            cliente.setId(id);

            PreparedStatement stmtCliente = null;
            String sqlCliente = "insert into Cliente(id,cnpj) values(?,?)";
            stmtCliente = this.conexao.prepareStatement(sqlCliente, Statement.RETURN_GENERATED_KEYS);

            stmtCliente.setInt(1, id);
            stmtCliente.setString(2, cliente.getCnpj());

            stmtCliente.executeUpdate();

            rsCliente = stmtCliente.getGeneratedKeys();

        }
        this.fecharConexao(stmtPessoa, rsPessoa);
    }

    public Cliente buscarId(int id) throws  SQLException{
        String sql = "Select Pessoa.id, Pessoa.nome, Pessoa.email," +
                " Cliente.cnpj from Pessoa " +
                "inner join Cliente ON Pessoa.id = Cliente.id" +
                " where Cliente.id = ?";

        PreparedStatement stmt = null;
        ResultSet rs = null;
        Cliente cliente = null;

        stmt = this.conexao.prepareStatement(sql);
        stmt.setInt(1, id);
        rs = stmt.executeQuery();

        if(rs.next()){
            cliente = new Cliente(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("email"),
                    rs.getString("cnpj")
            );
        }
        this.fecharConexao(stmt, rs);
        return cliente;
    }

    public Cliente buscarNome(String nome) throws  SQLException{
        nome = "%" +nome +"%";
        String sql = "Select Pessoa.id, Pessoa.nome, Pessoa.email, Cliente.cnpj "+
                " from Pessoa " +
                " inner join Cliente ON Pessoa.id = Cliente.id "+
                "where Pessoa.nome like ?";



        PreparedStatement stmt = this.conexao.prepareStatement(sql);
        stmt.setString(1, nome);
        ResultSet rs = stmt.executeQuery();

        Cliente cliente = null;


        if(rs.next()){
            cliente = new Cliente(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("email"),
                    rs.getString("cnpj")
            );
        }
        this.fecharConexao(stmt, rs);
        return cliente;
    }

    public void atualizar(Cliente cliente) throws SQLException{
        String sqlpessoa = "update Pessoa " +
                " set nome = ?, email= ? " +
                " where id =  ?";

        PreparedStatement stmtPessoa = this.conexao.prepareStatement(sqlpessoa);
        stmtPessoa.setString(1, cliente.getNome());
        stmtPessoa.setString(2, cliente.getEmail());
        stmtPessoa.setInt(3, cliente.getId());
        stmtPessoa.executeUpdate();



        String sqlCliente = "update Cliente " +
                " set cnpj = ? " +
                " where id =  ?";

        PreparedStatement stmtCliente = this.conexao.prepareStatement(sqlCliente);
        stmtCliente.setString(1, cliente.getCnpj());
        stmtCliente.setInt(2, cliente.getId());
        stmtCliente.executeUpdate();


        this.fecharConexao(stmtPessoa);
        this.fecharConexao(stmtCliente);

    }

    public void deletar(int id) throws SQLException{
        String sql = "Delete from Cliente where id = ?";
        PreparedStatement stmt = this.conexao.prepareStatement(sql);
        stmt.setInt(1, id);
        stmt.executeUpdate();
        this.fecharConexao(stmt);
    }

    public List<Cliente> listar() throws SQLException {
        var clientes = new ArrayList<Cliente>();
        String sql = "SELECT Pessoa.id, Pessoa.nome, Pessoa.email, Cliente.cnpj" +
                " FROM Cliente" +
                " inner join Pessoa on Cliente.id = Pessoa.id";
        PreparedStatement stmt = this.conexao.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            Cliente cliente = new Cliente(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("email"),
                    rs.getString("cnpj")
            );
            clientes.add(cliente);
        }
        this.fecharConexao(stmt, rs);
        return clientes;
    }
}
