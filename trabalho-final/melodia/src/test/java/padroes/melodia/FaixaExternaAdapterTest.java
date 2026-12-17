package padroes.melodia;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FaixaExternaAdapterTest {

    @Test
    void deveConverterFormatoExterno() {
        FaixaImportavel faixa = new FaixaExternaAdapter(new FaixaExterna("Night Drive", "Kai", 215500));

        assertEquals("Night Drive", faixa.getTitulo());
        assertEquals("Kai", faixa.getAutor());
        assertEquals(215, faixa.getDuracaoSegundos());
    }
}
