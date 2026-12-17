package padroes.melodia;

public class Podcast extends Midia {

    public Podcast(String titulo, String autor, int duracaoSegundos) {
        super(titulo, autor, duracaoSegundos);
    }

    @Override
    public String getTipo() {
        return "Podcast";
    }
}
