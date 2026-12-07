package br.com.treinos.dao;

import br.com.treinos.db.Conexao;
import br.com.treinos.model.Aluno;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AlunoDAO {

    public void inserir(Aluno aluno) throws SQLException {
        String sql = "INSERT INTO aluno (nome, email, data_nascimento, peso, altura) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement ps = Conexao.getConexao().prepareStatement(sql);
        ps.setString(1, aluno.getNome());
        ps.setString(2, aluno.getEmail());
        ps.setDate(3, Date.valueOf(aluno.getDataNascimento()));
        ps.setDouble(4, aluno.getPeso());
        ps.setDouble(5, aluno.getAltura());
        ps.executeUpdate();
        ps.close();
    }

    public List<Aluno> listar() throws SQLException {
        String sql = "SELECT * FROM aluno";
        PreparedStatement ps = Conexao.getConexao().prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        List<Aluno> alunos = new ArrayList<>();
        while (rs.next()) {
            alunos.add(mapear(rs));
        }
        rs.close();
        ps.close();
        return alunos;
    }

    public Aluno buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM aluno WHERE id = ?";
        PreparedStatement ps = Conexao.getConexao().prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        Aluno aluno = null;
        if (rs.next()) {
            aluno = mapear(rs);
        }
        rs.close();
        ps.close();
        return aluno;
    }

    public void atualizar(Aluno aluno) throws SQLException {
        String sql = "UPDATE aluno SET nome = ?, email = ?, data_nascimento = ?, peso = ?, altura = ? WHERE id = ?";
        PreparedStatement ps = Conexao.getConexao().prepareStatement(sql);
        ps.setString(1, aluno.getNome());
        ps.setString(2, aluno.getEmail());
        ps.setDate(3, Date.valueOf(aluno.getDataNascimento()));
        ps.setDouble(4, aluno.getPeso());
        ps.setDouble(5, aluno.getAltura());
        ps.setInt(6, aluno.getId());
        ps.executeUpdate();
        ps.close();
    }

    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM aluno WHERE id = ?";
        PreparedStatement ps = Conexao.getConexao().prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        ps.close();
    }

    private Aluno mapear(ResultSet rs) throws SQLException {
        Aluno a = new Aluno();
        a.setId(rs.getInt("id"));
        a.setNome(rs.getString("nome"));
        a.setEmail(rs.getString("email"));
        a.setDataNascimento(rs.getDate("data_nascimento").toLocalDate());
        a.setPeso(rs.getDouble("peso"));
        a.setAltura(rs.getDouble("altura"));
        return a;
    }
}
