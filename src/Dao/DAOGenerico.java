package Dao;

import util.ConexaoFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public abstract class DAOGenerico {
    protected Connection conexao;

    public DAOGenerico(){
        try {
            this.conexao = ConexaoFactory.getConnection();
        }catch (SQLException e){

        }
    }

    public void fecharConexao(PreparedStatement stmt) throws SQLException{
        this.fecharConexao(stmt, null);
    }

    public void fecharConexao(PreparedStatement stmt, ResultSet rs) throws SQLException{
        if(stmt!=null)
            stmt.close();
        if (rs!=null)
            rs.close();
        if (this.conexao != null)
            this.conexao.close();
    }
}
