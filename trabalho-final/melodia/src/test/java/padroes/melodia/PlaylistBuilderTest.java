package padroes.melodia;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PlaylistBuilderTest {

    @Test
    void deveMontarPlaylistCompleta() {
        Playlist playlist = new PlaylistBuilder()
                .nome("Foco")
                .descricao("Para estudar")
                .publica()
                .adicionar(new Musica("Aurora", "Lia", 200))
                .adicionar(new Podcast("Código Aberto", "Rui", 1800))
                .construir();

        assertEquals("Foco", playlist.getNome());
        assertEquals("Para estudar", playlist.getDescricao());
        assertTrue(playlist.isPublica());
        assertEquals(2, playlist.getMidias().size());
        assertEquals(2000, playlist.getDuracaoTotal());
    }

    @Test
    void deveUsarValoresPadrao() {
        Playlist playlist = new PlaylistBuilder().nome("Vazia").construir();

        assertFalse(playlist.isPublica());
        assertEquals("", playlist.getDescricao());
        assertEquals(0, playlist.getDuracaoTotal());
    }

    @Test
    void deveExigirNome() {
        assertThrows(IllegalStateException.class, () -> new PlaylistBuilder().construir());
    }
}
