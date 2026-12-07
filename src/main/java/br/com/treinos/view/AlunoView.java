package br.com.treinos.view;

import br.com.treinos.dao.AlunoDAO;
import br.com.treinos.model.Aluno;
import br.com.treinos.util.Entrada;
import br.com.treinos.util.Tela;

import java.sql.SQLException;
import java.util.List;

public class AlunoView {

    private AlunoDAO dao = new AlunoDAO();

    public void exibir() {
        int opcao;
        do {
            Tela.titulo("ALUNOS");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("3 - Atualizar");
            System.out.println("4 - Excluir");
            System.out.println("5 - Buscar por nome");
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
                    case 5:
                        buscarPorNome();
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
        Aluno aluno = new Aluno();
        lerDados(aluno);
        dao.inserir(aluno);
        Tela.sucesso("Aluno cadastrado!");
    }

    public void listar() throws SQLException {
        List<Aluno> alunos = dao.listar();
        if (alunos.isEmpty()) {
            Tela.aviso("Nenhum aluno cadastrado.");
            return;
        }
        ordenarPorNome(alunos);
        for (Aluno a : alunos) {
            Tela.mostrar(a);
        }
    }

    private void ordenarPorNome(List<Aluno> lista) {
        for (int i = 0; i < lista.size() - 1; i++) {
            for (int j = 0; j < lista.size() - 1 - i; j++) {
                if (lista.get(j).getNome().compareToIgnoreCase(lista.get(j + 1).getNome()) > 0) {
                    Aluno temp = lista.get(j);
                    lista.set(j, lista.get(j + 1));
                    lista.set(j + 1, temp);
                }
            }
        }
    }

    private void buscarPorNome() throws SQLException {
        String busca = Entrada.lerTexto("Nome para buscar: ").toLowerCase();
        List<Aluno> alunos = dao.listar();
        boolean encontrou = false;

        for (Aluno a : alunos) {
            if (a.getNome().toLowerCase().contains(busca)) {
                Tela.mostrar(a);
                encontrou = true;
            }
        }

        if (!encontrou) {
            Tela.aviso("Nenhum aluno encontrado.");
        }
    }

    private void atualizar() throws SQLException {
        listar();
        int id = Entrada.lerInt("\nID do aluno: ");
        Aluno aluno = dao.buscarPorId(id);
        if (aluno == null) {
            Tela.aviso("Aluno não encontrado.");
            return;
        }
        lerDados(aluno);
        dao.atualizar(aluno);
        Tela.sucesso("Aluno atualizado!");
    }

    private void excluir() throws SQLException {
        listar();
        int id = Entrada.lerInt("\nID do aluno: ");
        Aluno aluno = dao.buscarPorId(id);
        if (aluno == null) {
            Tela.aviso("Aluno não encontrado.");
            return;
        }
        if (Entrada.confirmar("Excluir " + aluno.getNome() + " e as fichas dele?")) {
            dao.excluir(id);
            Tela.sucesso("Aluno excluído!");
        }
    }

    private void lerDados(Aluno aluno) {
        aluno.setNome(Entrada.lerTexto("Nome: "));
        aluno.setEmail(Entrada.lerTexto("E-mail: "));
        aluno.setDataNascimento(Entrada.lerData("Data de nascimento (dd/mm/aaaa): "));
        aluno.setPeso(Entrada.lerDouble("Peso (kg): "));
        aluno.setAltura(Entrada.lerDouble("Altura (m): "));
    }
}
