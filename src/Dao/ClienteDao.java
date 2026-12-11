package Dao;

import modelo.Cliente;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ClienteDao extends DAOGenerico{
    public void salvar(Cliente cliente) throws SQLException{
        PreparedStatement stmt = null;
        ResultSet rs = null;

        String sql = "insert into Cliente(nome,email,cnpj) values(?,?,?)";
        stmt = this.conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        stmt.setString(1, cliente.getNome());
        stmt.setString(2, cliente.getEmail());
        stmt.setString(3, cliente.getCnpj());
        stmt.executeUpdate();
        rs = stmt.getGeneratedKeys();
        if (rs.next()) {
            cliente.setId(rs.getInt(1));
        }
        this.fecharConexao(stmt, rs);
    }
}
