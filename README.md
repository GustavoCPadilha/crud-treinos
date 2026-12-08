# CRUD de Treinos

Sistema de console em Java para gerenciar alunos, exercícios e fichas de treino de uma academia, com os dados salvos em MySQL.

Trabalho final da disciplina: CRUD com persistência em Java.

## Tecnologias

- Java 17
- MySQL 8
- JDBC (driver `mysql-connector-j`)
- Maven

## Como rodar

1. Execute o script `sql/schema.sql` no MySQL Workbench (Ctrl+Shift+Enter). Ele cria o banco `treinos_db`, as tabelas e alguns dados de exemplo.
2. Em `src/main/java/br/com/treinos/db/Conexao.java`, coloque o usuário e a senha do seu MySQL.
3. Abra a pasta no IntelliJ e rode a classe `Main`.

## Banco de dados

```
aluno 1 ── N ficha_treino 1 ── N ficha_exercicio N ── 1 exercicio
```

- `aluno`: dados do aluno (nome, e-mail, nascimento, peso e altura)
- `exercicio`: exercícios da academia e o grupo muscular de cada um
- `ficha_treino`: as fichas de cada aluno (Treino A, Treino B...)
- `ficha_exercicio`: liga as fichas aos exercícios, com séries, repetições, carga e ordem

## Estrutura

```
src/main/java/br/com/treinos/
├── Main.java    menu principal
├── db/          conexão com o banco
├── model/       classes com os dados (Aluno, Exercicio, FichaTreino, FichaExercicio)
├── dao/         comandos SQL de cada tabela
├── view/        menus do console
└── util/        leitura do teclado e mensagens na tela
```

## Funcionalidades

- Alunos: cadastrar, listar (ordenado por nome), atualizar, excluir e buscar por nome
- Exercícios: cadastrar, listar, atualizar e excluir
- Fichas: criar, listar, ver ficha completa, atualizar, excluir, adicionar e remover exercícios

## Conceitos aplicados

| Conceito | Onde |
|---|---|
| Ordenação (Bubble Sort) | `AlunoView.ordenarPorNome()` |
| Pesquisa (busca sequencial) | `AlunoView.buscarPorNome()` |
| Interface | `model/Exibivel.java` |
| Classe abstrata | `model/Entidade.java` |
| Herança | `Aluno`, `Exercicio` e `FichaTreino` herdam de `Entidade` |
| Polimorfismo | método `exibir()` sobrescrito em cada model e usado em `Tela.mostrar()` |
| Encapsulamento | atributos `private` com getters e setters nos models |

## Uso de IA

Este README foi escrito com o auxílio do Claude (Anthropic), que também me apoiou durante o desenvolvimento para testar algumas funcionalidades do sistema e tirar dúvidas sobre o código.
