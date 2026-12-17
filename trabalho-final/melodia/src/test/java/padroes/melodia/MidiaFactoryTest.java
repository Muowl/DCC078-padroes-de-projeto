package padroes.melodia;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MidiaFactoryTest {

    @Test
    void deveCriarMusica() {
        Midia midia = MidiaFactory.criar("musica", "Aurora", "Lia", 200);

        assertEquals("Música: Aurora - Lia", midia.descrever());
    }

    @Test
    void deveCriarPodcast() {
        Midia midia = MidiaFactory.criar("podcast", "Código Aberto", "Rui", 1800);

        assertEquals("Podcast: Código Aberto - Rui", midia.descrever());
    }

    @Test
    void deveRejeitarDadosInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> MidiaFactory.criar("video", "X", "Y", 10));
        assertThrows(IllegalArgumentException.class, () -> MidiaFactory.criar("musica", "", "Y", 10));
        assertThrows(IllegalArgumentException.class, () -> MidiaFactory.criar("musica", "X", "Y", 0));
    }
}
