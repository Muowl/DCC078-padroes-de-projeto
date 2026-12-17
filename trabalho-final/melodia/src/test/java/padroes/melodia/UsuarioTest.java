package padroes.melodia;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class UsuarioTest {

    private final Artista artista = new Artista("Lia");
    private final Midia lancamento = new Musica("Horizonte", "Lia", 210);

    @Test
    void deveNotificarTodosOsSeguidores() {
        Usuario ana = new Usuario("Ana");
        Usuario bruno = new Usuario("Bruno");
        ana.seguir(artista);
        bruno.seguir(artista);

        artista.anunciar(lancamento);

        assertEquals(List.of("Ana, Lia lançou Horizonte"), ana.getNotificacoes());
        assertEquals(List.of("Bruno, Lia lançou Horizonte"), bruno.getNotificacoes());
    }

    @Test
    void naoDeveNotificarQuemNaoSegue() {
        Usuario ana = new Usuario("Ana");
        ana.seguir(artista);
        ana.deixarDeSeguir(artista);

        artista.anunciar(lancamento);

        assertEquals(List.of(), ana.getNotificacoes());
    }
}
