package padroes.melodia;

public class MidiaFactory {

    public static Midia criar(String tipo, String titulo, String autor, int duracaoSegundos) {
        switch (tipo) {
            case "musica":
                return new Musica(titulo, autor, duracaoSegundos);
            case "podcast":
                return new Podcast(titulo, autor, duracaoSegundos);
            default:
                throw new IllegalArgumentException("Tipo de mídia inexistente: " + tipo);
        }
    }
}
