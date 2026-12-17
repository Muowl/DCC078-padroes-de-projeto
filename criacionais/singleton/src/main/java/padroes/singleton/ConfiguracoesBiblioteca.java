package padroes.singleton;

public class ConfiguracoesBiblioteca {

    private static ConfiguracoesBiblioteca instancia = new ConfiguracoesBiblioteca();

    private String nomeBiblioteca;
    private int diasEmprestimo;

    private ConfiguracoesBiblioteca() {
    }

    public static ConfiguracoesBiblioteca getInstance() {
        return instancia;
    }

    public String getNomeBiblioteca() {
        return nomeBiblioteca;
    }

    public void setNomeBiblioteca(String nomeBiblioteca) {
        this.nomeBiblioteca = nomeBiblioteca;
    }

    public int getDiasEmprestimo() {
        return diasEmprestimo;
    }

    public void setDiasEmprestimo(int diasEmprestimo) {
        this.diasEmprestimo = diasEmprestimo;
    }
}
