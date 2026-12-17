package padroes.melodia;

import java.util.List;

public class MelodiaFacade {

    private final Player player = new Player();

    public Midia cadastrar(String tipo, String titulo, String autor, int duracaoSegundos) {
        Midia midia = MidiaFactory.criar(tipo, titulo, autor, duracaoSegundos);
        Catalogo.getInstancia().adicionar(midia);
        return midia;
    }

    public Midia importar(FaixaExterna externa) {
        FaixaImportavel faixa = new FaixaExternaAdapter(externa);
        return cadastrar("musica", faixa.getTitulo(), faixa.getAutor(), faixa.getDuracaoSegundos());
    }

    public Playlist criarPlaylist(String nome, String... titulos) {
        PlaylistBuilder builder = new PlaylistBuilder().nome(nome);
        for (String titulo : titulos) {
            builder.adicionar(Catalogo.getInstancia().buscar(titulo));
        }
        return builder.construir();
    }

    public List<String> tocar(Playlist playlist, OrdemReproducao ordem) {
        player.setOrdem(ordem);
        return player.tocar(playlist);
    }

    public Midia lancar(Artista artista, String titulo, int duracaoSegundos) {
        Midia midia = cadastrar("musica", titulo, artista.getNome(), duracaoSegundos);
        artista.anunciar(midia);
        return midia;
    }
}
