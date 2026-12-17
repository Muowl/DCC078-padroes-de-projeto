package padroes.melodia;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MelodiaFacadeTest {

    private final MelodiaFacade melodia = new MelodiaFacade();

    @BeforeEach
    void limpar() {
        Catalogo.getInstancia().limpar();
    }

    @Test
    void deveCriarETocarPlaylist() {
        melodia.cadastrar("musica", "Aurora", "Lia", 200);
        melodia.importar(new FaixaExterna("Night Drive", "Kai", 215500));

        Playlist playlist = melodia.criarPlaylist("Foco", "Aurora", "Night Drive");

        assertEquals(415, playlist.getDuracaoTotal());
        assertEquals(List.of("Tocando Música: Aurora - Lia", "Tocando Música: Night Drive - Kai"),
                melodia.tocar(playlist, new OrdemSequencial()));
    }

    @Test
    void deveCatalogarLancamentoEAvisarSeguidor() {
        Artista lia = new Artista("Lia");
        Usuario ana = new Usuario("Ana");
        ana.seguir(lia);

        melodia.lancar(lia, "Horizonte", 210);

        assertEquals("Horizonte", Catalogo.getInstancia().buscar("Horizonte").getTitulo());
        assertEquals(List.of("Ana, Lia lançou Horizonte"), ana.getNotificacoes());
    }

    @Test
    void deveRejeitarPlaylistComTituloInexistente() {
        assertThrows(IllegalArgumentException.class, () -> melodia.criarPlaylist("Foco", "Nada"));
    }
}
