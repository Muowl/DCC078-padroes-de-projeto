package padroes.melodia;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CatalogoTest {

    @BeforeEach
    void limpar() {
        Catalogo.getInstancia().limpar();
    }

    @Test
    void deveExistirUmUnicoCatalogo() {
        assertSame(Catalogo.getInstancia(), Catalogo.getInstancia());
    }

    @Test
    void deveBuscarMidiaPeloTitulo() {
        Midia musica = new Musica("Aurora", "Lia", 200);
        Catalogo.getInstancia().adicionar(musica);

        assertSame(musica, Catalogo.getInstancia().buscar("aurora"));
        assertEquals(1, Catalogo.getInstancia().getTotal());
    }

    @Test
    void deveRejeitarTituloInexistente() {
        assertThrows(IllegalArgumentException.class, () -> Catalogo.getInstancia().buscar("Nada"));
    }
}
