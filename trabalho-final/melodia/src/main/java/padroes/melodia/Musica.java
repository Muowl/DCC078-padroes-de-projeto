package padroes.melodia;

public class Musica extends Midia {

    public Musica(String titulo, String autor, int duracaoSegundos) {
        super(titulo, autor, duracaoSegundos);
    }

    @Override
    public String getTipo() {
        return "Música";
    }
}
