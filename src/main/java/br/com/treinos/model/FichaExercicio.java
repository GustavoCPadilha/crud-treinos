package br.com.treinos.model;

public class FichaExercicio implements Exibivel {

    private int fichaId;
    private int exercicioId;
    private String exercicioNome;
    private String grupoMuscular;
    private int series;
    private int repeticoes;
    private double carga;
    private int ordem;

    public int getFichaId() { return fichaId; }
    public void setFichaId(int fichaId) { this.fichaId = fichaId; }

    public int getExercicioId() { return exercicioId; }
    public void setExercicioId(int exercicioId) { this.exercicioId = exercicioId; }

    public String getExercicioNome() { return exercicioNome; }
    public void setExercicioNome(String exercicioNome) { this.exercicioNome = exercicioNome; }

    public String getGrupoMuscular() { return grupoMuscular; }
    public void setGrupoMuscular(String grupoMuscular) { this.grupoMuscular = grupoMuscular; }

    public int getSeries() { return series; }
    public void setSeries(int series) { this.series = series; }

    public int getRepeticoes() { return repeticoes; }
    public void setRepeticoes(int repeticoes) { this.repeticoes = repeticoes; }

    public double getCarga() { return carga; }
    public void setCarga(double carga) { this.carga = carga; }

    public int getOrdem() { return ordem; }
    public void setOrdem(int ordem) { this.ordem = ordem; }

    @Override
    public String exibir() {
        return ordem + ". " + exercicioNome + " (" + grupoMuscular + ") - " + series + "x" + repeticoes
                + " com " + carga + " kg  [ID do exercício: " + exercicioId + "]";
    }
}
