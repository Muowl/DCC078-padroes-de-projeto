package br.ufjf.dcc.visitor;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Collections;
import static org.junit.jupiter.api.Assertions.assertEquals;

class InventarioTest {
    private final Inventario inventario = new Inventario();
    @Test void geraRelatorioParaCadaTipo() {
        assertEquals(Arrays.asList("Computador PC-1: 16 GB de memoria", "Impressora IMP-1: 25 paginas por minuto"),
            inventario.avaliar(Arrays.asList(new Computador("PC-1", 16), new Impressora("IMP-1", 25)), new RelatorioInventario()));
    }
    @Test void diagnosticaAtivosAbaixoDosLimites() {
        assertEquals(Arrays.asList("Ampliar memoria", "Avaliar substituicao"), inventario.avaliar(
            Arrays.asList(new Computador("PC-2", 7), new Impressora("IMP-2", 19)), new DiagnosticoAtualizacao()));
    }
    @Test void aceitaValoresNoLimite() {
        assertEquals(Arrays.asList("Memoria adequada", "Velocidade adequada"), inventario.avaliar(
            Arrays.asList(new Computador("PC-3", 8), new Impressora("IMP-3", 20)), new DiagnosticoAtualizacao()));
    }
    @Test void inventarioVazioProduzListaVazia() {
        assertEquals(Collections.emptyList(), inventario.avaliar(Collections.emptyList(), new RelatorioInventario()));
    }
}
