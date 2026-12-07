package br.com.treinos.dao;

import br.com.treinos.db.Conexao;
import br.com.treinos.model.FichaExercicio;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FichaExercicioDAO {

    public void adicionar(FichaExercicio item) throws SQLException {
        String sql = "INSERT INTO ficha_exercicio (ficha_id, exercicio_id, series, repeticoes, carga, ordem) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";
        PreparedStatement ps = Conexao.getConexao().prepareStatement(sql);
        ps.setInt(1, item.getFichaId());
        ps.setInt(2, item.getExercicioId());
        ps.setInt(3, item.getSeries());
        ps.setInt(4, item.getRepeticoes());
        ps.setDouble(5, item.getCarga());
        ps.setInt(6, item.getOrdem());
        ps.executeUpdate();
        ps.close();
    }

    public List<FichaExercicio> listarPorFicha(int fichaId) throws SQLException {
        String sql = "SELECT ficha_exercicio.ficha_id, ficha_exercicio.exercicio_id, ficha_exercicio.series, "
                   + "ficha_exercicio.repeticoes, ficha_exercicio.carga, ficha_exercicio.ordem, "
                   + "exercicio.nome AS exercicio_nome, exercicio.grupo_muscular "
                   + "FROM ficha_exercicio "
                   + "JOIN exercicio ON exercicio.id = ficha_exercicio.exercicio_id "
                   + "WHERE ficha_exercicio.ficha_id = ? "
                   + "ORDER BY ficha_exercicio.ordem";
        PreparedStatement ps = Conexao.getConexao().prepareStatement(sql);
        ps.setInt(1, fichaId);
        ResultSet rs = ps.executeQuery();

        List<FichaExercicio> lista = new ArrayList<>();
        while (rs.next()) {
            lista.add(mapear(rs));
        }
        rs.close();
        ps.close();
        return lista;
    }

    public void remover(int fichaId, int exercicioId) throws SQLException {
        String sql = "DELETE FROM ficha_exercicio WHERE ficha_id = ? AND exercicio_id = ?";
        PreparedStatement ps = Conexao.getConexao().prepareStatement(sql);
        ps.setInt(1, fichaId);
        ps.setInt(2, exercicioId);
        ps.executeUpdate();
        ps.close();
    }

    private FichaExercicio mapear(ResultSet rs) throws SQLException {
        FichaExercicio fe = new FichaExercicio();
        fe.setFichaId(rs.getInt("ficha_id"));
        fe.setExercicioId(rs.getInt("exercicio_id"));
        fe.setExercicioNome(rs.getString("exercicio_nome"));
        fe.setGrupoMuscular(rs.getString("grupo_muscular"));
        fe.setSeries(rs.getInt("series"));
        fe.setRepeticoes(rs.getInt("repeticoes"));
        fe.setCarga(rs.getDouble("carga"));
        fe.setOrdem(rs.getInt("ordem"));
        return fe;
    }
}
