package br.com.treinos.model;

public class Exercicio extends Entidade {

    private String nome;
    private String grupoMuscular;
    private String descricao;

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getGrupoMuscular() { return grupoMuscular; }
    public void setGrupoMuscular(String grupoMuscular) { this.grupoMuscular = grupoMuscular; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    @Override
    public String exibir() {
        return getId() + " | " + nome + " | " + grupoMuscular + " | " + descricao;
    }
}
