package br.com.treinos.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class FichaTreino extends Entidade {

    private int alunoId;
    private String alunoNome;
    private String nome;
    private String objetivo;
    private LocalDate dataInicio;

    public int getAlunoId() { return alunoId; }
    public void setAlunoId(int alunoId) { this.alunoId = alunoId; }

    public String getAlunoNome() { return alunoNome; }
    public void setAlunoNome(String alunoNome) { this.alunoNome = alunoNome; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getObjetivo() { return objetivo; }
    public void setObjetivo(String objetivo) { this.objetivo = objetivo; }

    public LocalDate getDataInicio() { return dataInicio; }
    public void setDataInicio(LocalDate dataInicio) { this.dataInicio = dataInicio; }

    @Override
    public String exibir() {
        return getId() + " | " + alunoNome + " | " + nome + " | " + objetivo + " | início "
                + dataInicio.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }
}
