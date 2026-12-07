package br.com.treinos;

import br.com.treinos.db.Conexao;
import br.com.treinos.util.Entrada;
import br.com.treinos.util.Tela;
import br.com.treinos.view.AlunoView;
import br.com.treinos.view.ExercicioView;
import br.com.treinos.view.FichaView;

import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {
        try {
            Conexao.getConexao();
        } catch (SQLException e) {
            System.out.println("Não foi possível conectar ao banco: " + e.getMessage());
            return;
        }

        AlunoView alunoView = new AlunoView();
        ExercicioView exercicioView = new ExercicioView();
        FichaView fichaView = new FichaView();

        int opcao;
        do {
            Tela.titulo("SISTEMA DE TREINOS");
            System.out.println("1 - Alunos");
            System.out.println("2 - Exercícios");
            System.out.println("3 - Fichas de treino");
            System.out.println("0 - Sair");
            opcao = Entrada.lerInt("Opção: ");

            switch (opcao) {
                case 1:
                    alunoView.exibir();
                    break;
                case 2:
                    exercicioView.exibir();
                    break;
                case 3:
                    fichaView.exibir();
                    break;
                case 0:
                    System.out.println("Até mais!");
                    break;
                default:
                    Tela.aviso("Opção inválida.");
            }
        } while (opcao != 0);
    }
}
