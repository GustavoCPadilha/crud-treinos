package br.com.treinos.model;

public abstract class Entidade implements Exibivel {

    private int id;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
}
