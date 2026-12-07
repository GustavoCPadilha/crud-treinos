package br.com.treinos.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Aluno extends Entidade {

    private String nome;
    private String email;
    private LocalDate dataNascimento;
    private double peso;
    private double altura;

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public LocalDate getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(LocalDate dataNascimento) { this.dataNascimento = dataNascimento; }

    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }

    public double getAltura() { return altura; }
    public void setAltura(double altura) { this.altura = altura; }

    @Override
    public String exibir() {
        return getId() + " | " + nome + " | " + email + " | "
                + dataNascimento.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + " | "
                + peso + " kg | " + altura + " m";
    }
}
