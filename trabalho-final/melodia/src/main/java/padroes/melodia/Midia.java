package padroes.melodia;

public abstract class Midia {

    private final String titulo;
    private final String autor;
    private final int duracaoSegundos;

    protected Midia(String titulo, String autor, int duracaoSegundos) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("Título obrigatório");
        }
        if (duracaoSegundos <= 0) {
            throw new IllegalArgumentException("Duração deve ser positiva");
        }
        this.titulo = titulo;
        this.autor = autor;
        this.duracaoSegundos = duracaoSegundos;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getDuracaoSegundos() {
        return duracaoSegundos;
    }

    public abstract String getTipo();

    public String descrever() {
        return getTipo() + ": " + titulo + " - " + autor;
    }
}
