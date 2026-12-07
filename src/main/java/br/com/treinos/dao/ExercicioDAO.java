package br.com.treinos.dao;

import br.com.treinos.db.Conexao;
import br.com.treinos.model.Exercicio;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ExercicioDAO {

    public void inserir(Exercicio ex) throws SQLException {
        String sql = "INSERT INTO exercicio (nome, grupo_muscular, descricao) VALUES (?, ?, ?)";
        PreparedStatement ps = Conexao.getConexao().prepareStatement(sql);
        ps.setString(1, ex.getNome());
        ps.setString(2, ex.getGrupoMuscular());
        ps.setString(3, ex.getDescricao());
        ps.executeUpdate();
        ps.close();
    }

    public List<Exercicio> listar() throws SQLException {
        String sql = "SELECT * FROM exercicio ORDER BY grupo_muscular, nome";
        PreparedStatement ps = Conexao.getConexao().prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        List<Exercicio> lista = new ArrayList<>();
        while (rs.next()) {
            lista.add(mapear(rs));
        }
        rs.close();
        ps.close();
        return lista;
    }

    public Exercicio buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM exercicio WHERE id = ?";
        PreparedStatement ps = Conexao.getConexao().prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        Exercicio ex = null;
        if (rs.next()) {
            ex = mapear(rs);
        }
        rs.close();
        ps.close();
        return ex;
    }

    public void atualizar(Exercicio ex) throws SQLException {
        String sql = "UPDATE exercicio SET nome = ?, grupo_muscular = ?, descricao = ? WHERE id = ?";
        PreparedStatement ps = Conexao.getConexao().prepareStatement(sql);
        ps.setString(1, ex.getNome());
        ps.setString(2, ex.getGrupoMuscular());
        ps.setString(3, ex.getDescricao());
        ps.setInt(4, ex.getId());
        ps.executeUpdate();
        ps.close();
    }

    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM exercicio WHERE id = ?";
        PreparedStatement ps = Conexao.getConexao().prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        ps.close();
    }

    private Exercicio mapear(ResultSet rs) throws SQLException {
        Exercicio e = new Exercicio();
        e.setId(rs.getInt("id"));
        e.setNome(rs.getString("nome"));
        e.setGrupoMuscular(rs.getString("grupo_muscular"));
        e.setDescricao(rs.getString("descricao"));
        return e;
    }
}
