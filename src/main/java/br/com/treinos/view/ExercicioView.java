package br.com.treinos.view;

import br.com.treinos.dao.ExercicioDAO;
import br.com.treinos.model.Exercicio;
import br.com.treinos.util.Entrada;
import br.com.treinos.util.Tela;

import java.sql.SQLException;
import java.util.List;

public class ExercicioView {

    private ExercicioDAO dao = new ExercicioDAO();

    public void exibir() {
        int opcao;
        do {
            Tela.titulo("EXERCÍCIOS");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("3 - Atualizar");
            System.out.println("4 - Excluir");
            System.out.println("0 - Voltar");
            opcao = Entrada.lerInt("Opção: ");

            try {
                switch (opcao) {
                    case 1:
                        cadastrar();
                        break;
                    case 2:
                        listar();
                        break;
                    case 3:
                        atualizar();
                        break;
                    case 4:
                        excluir();
                        break;
                    case 0:
                        break;
                    default:
                        Tela.aviso("Opção inválida.");
                }
            } catch (SQLException e) {
                System.out.println("Erro no banco: " + e.getMessage());
            }

            if (opcao != 0) {
                Entrada.pausar();
            }
        } while (opcao != 0);
    }

    private void cadastrar() throws SQLException {
        Exercicio ex = new Exercicio();
        lerDados(ex);
        dao.inserir(ex);
        Tela.sucesso("Exercício cadastrado!");
    }

    public void listar() throws SQLException {
        List<Exercicio> lista = dao.listar();
        if (lista.isEmpty()) {
            Tela.aviso("Nenhum exercício cadastrado.");
            return;
        }
        for (Exercicio e : lista) {
            Tela.mostrar(e);
        }
    }

    private void atualizar() throws SQLException {
        listar();
        int id = Entrada.lerInt("\nID do exercício: ");
        Exercicio ex = dao.buscarPorId(id);
        if (ex == null) {
            Tela.aviso("Exercício não encontrado.");
            return;
        }
        lerDados(ex);
        dao.atualizar(ex);
        Tela.sucesso("Exercício atualizado!");
    }

    private void excluir() throws SQLException {
        listar();
        int id = Entrada.lerInt("\nID do exercício: ");
        Exercicio ex = dao.buscarPorId(id);
        if (ex == null) {
            Tela.aviso("Exercício não encontrado.");
            return;
        }
        if (Entrada.confirmar("Excluir " + ex.getNome() + "?")) {
            dao.excluir(id);
            Tela.sucesso("Exercício excluído!");
        }
    }

    private void lerDados(Exercicio ex) {
        ex.setNome(Entrada.lerTexto("Nome: "));
        ex.setGrupoMuscular(Entrada.lerTexto("Grupo muscular: "));
        ex.setDescricao(Entrada.lerTexto("Descrição: "));
    }
}
