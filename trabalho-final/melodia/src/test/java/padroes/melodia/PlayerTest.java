package padroes.melodia;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PlayerTest {

    private final Playlist playlist = new PlaylistBuilder()
            .nome("Teste")
            .adicionar(new Musica("Maré", "Lia", 185))
            .adicionar(new Musica("Aurora", "Lia", 200))
            .construir();

    @Test
    void deveTocarNaOrdemDaPlaylistPorPadrao() {
        assertEquals(List.of("Tocando Música: Maré - Lia", "Tocando Música: Aurora - Lia"),
                new Player().tocar(playlist));
    }

    @Test
    void deveTocarEmOrdemAlfabetica() {
        Player player = new Player();
        player.setOrdem(new OrdemAlfabetica());

        assertEquals(List.of("Tocando Música: Aurora - Lia", "Tocando Música: Maré - Lia"),
                player.tocar(playlist));
    }

    @Test
    void deveEmbaralharSemPerderItensNemAlterarAPlaylist() {
        List<Midia> embaralhadas = new OrdemAleatoria(new Random(1)).ordenar(playlist.getMidias());

        assertEquals(2, embaralhadas.size());
        assertEquals(true, embaralhadas.containsAll(playlist.getMidias()));
        assertEquals("Maré", playlist.getMidias().get(0).getTitulo());
    }
}
