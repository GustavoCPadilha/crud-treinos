package br.com.treinos.dao;

import br.com.treinos.db.Conexao;
import br.com.treinos.model.FichaTreino;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FichaTreinoDAO {

    public void inserir(FichaTreino ficha) throws SQLException {
        String sql = "INSERT INTO ficha_treino (aluno_id, nome, objetivo, data_inicio) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = Conexao.getConexao().prepareStatement(sql);
        ps.setInt(1, ficha.getAlunoId());
        ps.setString(2, ficha.getNome());
        ps.setString(3, ficha.getObjetivo());
        ps.setDate(4, Date.valueOf(ficha.getDataInicio()));
        ps.executeUpdate();
        ps.close();
    }

    public List<FichaTreino> listar() throws SQLException {
        String sql = "SELECT ficha_treino.id, ficha_treino.aluno_id, ficha_treino.nome, ficha_treino.objetivo, "
                   + "ficha_treino.data_inicio, aluno.nome AS aluno_nome "
                   + "FROM ficha_treino "
                   + "JOIN aluno ON aluno.id = ficha_treino.aluno_id "
                   + "ORDER BY aluno.nome, ficha_treino.nome";
        PreparedStatement ps = Conexao.getConexao().prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        List<FichaTreino> lista = new ArrayList<>();
        while (rs.next()) {
            lista.add(mapear(rs));
        }
        rs.close();
        ps.close();
        return lista;
    }

    public FichaTreino buscarPorId(int id) throws SQLException {
        String sql = "SELECT ficha_treino.id, ficha_treino.aluno_id, ficha_treino.nome, ficha_treino.objetivo, "
                   + "ficha_treino.data_inicio, aluno.nome AS aluno_nome "
                   + "FROM ficha_treino "
                   + "JOIN aluno ON aluno.id = ficha_treino.aluno_id "
                   + "WHERE ficha_treino.id = ?";
        PreparedStatement ps = Conexao.getConexao().prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        FichaTreino ficha = null;
        if (rs.next()) {
            ficha = mapear(rs);
        }
        rs.close();
        ps.close();
        return ficha;
    }

    public void atualizar(FichaTreino ficha) throws SQLException {
        String sql = "UPDATE ficha_treino SET nome = ?, objetivo = ?, data_inicio = ? WHERE id = ?";
        PreparedStatement ps = Conexao.getConexao().prepareStatement(sql);
        ps.setString(1, ficha.getNome());
        ps.setString(2, ficha.getObjetivo());
        ps.setDate(3, Date.valueOf(ficha.getDataInicio()));
        ps.setInt(4, ficha.getId());
        ps.executeUpdate();
        ps.close();
    }

    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM ficha_treino WHERE id = ?";
        PreparedStatement ps = Conexao.getConexao().prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        ps.close();
    }

    private FichaTreino mapear(ResultSet rs) throws SQLException {
        FichaTreino f = new FichaTreino();
        f.setId(rs.getInt("id"));
        f.setAlunoId(rs.getInt("aluno_id"));
        f.setAlunoNome(rs.getString("aluno_nome"));
        f.setNome(rs.getString("nome"));
        f.setObjetivo(rs.getString("objetivo"));
        f.setDataInicio(rs.getDate("data_inicio").toLocalDate());
        return f;
    }
}
