package br.com.treinos.view;

import br.com.treinos.dao.AlunoDAO;
import br.com.treinos.dao.ExercicioDAO;
import br.com.treinos.dao.FichaExercicioDAO;
import br.com.treinos.dao.FichaTreinoDAO;
import br.com.treinos.model.FichaExercicio;
import br.com.treinos.model.FichaTreino;
import br.com.treinos.util.Entrada;
import br.com.treinos.util.Tela;

import java.sql.SQLException;
import java.util.List;

public class FichaView {

    private FichaTreinoDAO fichaDao = new FichaTreinoDAO();
    private FichaExercicioDAO itemDao = new FichaExercicioDAO();
    private AlunoDAO alunoDao = new AlunoDAO();
    private ExercicioDAO exercicioDao = new ExercicioDAO();

    private AlunoView alunoView = new AlunoView();
    private ExercicioView exercicioView = new ExercicioView();

    public void exibir() {
        int opcao;
        do {
            Tela.titulo("FICHAS DE TREINO");
            System.out.println("1 - Criar ficha");
            System.out.println("2 - Listar fichas");
            System.out.println("3 - Ver ficha completa");
            System.out.println("4 - Atualizar ficha");
            System.out.println("5 - Excluir ficha");
            System.out.println("6 - Adicionar exercício à ficha");
            System.out.println("7 - Remover exercício da ficha");
            System.out.println("0 - Voltar");
            opcao = Entrada.lerInt("Opção: ");

            try {
                switch (opcao) {
                    case 1:
                        criar();
                        break;
                    case 2:
                        listar();
                        break;
                    case 3:
                        verFicha();
                        break;
                    case 4:
                        atualizar();
                        break;
                    case 5:
                        excluir();
                        break;
                    case 6:
                        adicionarExercicio();
                        break;
                    case 7:
                        removerExercicio();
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

    private void criar() throws SQLException {
        alunoView.listar();
        int alunoId = Entrada.lerInt("\nID do aluno: ");
        if (alunoDao.buscarPorId(alunoId) == null) {
            Tela.aviso("Aluno não encontrado.");
            return;
        }
        FichaTreino ficha = new FichaTreino();
        ficha.setAlunoId(alunoId);
        lerDados(ficha);
        fichaDao.inserir(ficha);
        Tela.sucesso("Ficha criada! Use a opção 6 para adicionar exercícios.");
    }

    private void listar() throws SQLException {
        List<FichaTreino> fichas = fichaDao.listar();
        if (fichas.isEmpty()) {
            Tela.aviso("Nenhuma ficha cadastrada.");
            return;
        }
        for (FichaTreino f : fichas) {
            Tela.mostrar(f);
        }
    }

    private void verFicha() throws SQLException {
        FichaTreino ficha = escolherFicha();
        if (ficha == null) {
            return;
        }
        Tela.titulo(ficha.getNome() + " - " + ficha.getAlunoNome());
        System.out.println("Objetivo: " + ficha.getObjetivo());

        List<FichaExercicio> itens = itemDao.listarPorFicha(ficha.getId());
        if (itens.isEmpty()) {
            Tela.aviso("Ficha sem exercícios.");
            return;
        }
        for (FichaExercicio i : itens) {
            Tela.mostrar(i);
        }
    }

    private void atualizar() throws SQLException {
        FichaTreino ficha = escolherFicha();
        if (ficha == null) {
            return;
        }
        lerDados(ficha);
        fichaDao.atualizar(ficha);
        Tela.sucesso("Ficha atualizada!");
    }

    private void excluir() throws SQLException {
        FichaTreino ficha = escolherFicha();
        if (ficha == null) {
            return;
        }
        if (Entrada.confirmar("Excluir " + ficha.getNome() + " de " + ficha.getAlunoNome() + "?")) {
            fichaDao.excluir(ficha.getId());
            Tela.sucesso("Ficha excluída!");
        }
    }

    private void adicionarExercicio() throws SQLException {
        FichaTreino ficha = escolherFicha();
        if (ficha == null) {
            return;
        }
        exercicioView.listar();
        int exercicioId = Entrada.lerInt("\nID do exercício: ");
        if (exercicioDao.buscarPorId(exercicioId) == null) {
            Tela.aviso("Exercício não encontrado.");
            return;
        }
        FichaExercicio item = new FichaExercicio();
        item.setFichaId(ficha.getId());
        item.setExercicioId(exercicioId);
        item.setSeries(Entrada.lerInt("Séries: "));
        item.setRepeticoes(Entrada.lerInt("Repetições: "));
        item.setCarga(Entrada.lerDouble("Carga (kg): "));
        item.setOrdem(Entrada.lerInt("Ordem na ficha: "));
        itemDao.adicionar(item);
        Tela.sucesso("Exercício adicionado à ficha!");
    }

    private void removerExercicio() throws SQLException {
        FichaTreino ficha = escolherFicha();
        if (ficha == null) {
            return;
        }
        int exercicioId = Entrada.lerInt("ID do exercício a remover: ");
        itemDao.remover(ficha.getId(), exercicioId);
        Tela.sucesso("Exercício removido da ficha!");
    }

    private FichaTreino escolherFicha() throws SQLException {
        listar();
        int id = Entrada.lerInt("\nID da ficha: ");
        FichaTreino ficha = fichaDao.buscarPorId(id);
        if (ficha == null) {
            Tela.aviso("Ficha não encontrada.");
        }
        return ficha;
    }

    private void lerDados(FichaTreino ficha) {
        ficha.setNome(Entrada.lerTexto("Nome da ficha (ex.: Treino A): "));
        ficha.setObjetivo(Entrada.lerTexto("Objetivo: "));
        ficha.setDataInicio(Entrada.lerData("Data de início (dd/mm/aaaa): "));
    }
}
