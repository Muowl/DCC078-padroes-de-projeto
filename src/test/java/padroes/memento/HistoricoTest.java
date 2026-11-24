package padroes.memento;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HistoricoTest {

    private final EditorTexto editor = new EditorTexto();
    private final Historico historico = new Historico();

    @Test
    void deveDesfazerUltimaEdicaoDeTexto() {
        editor.escrever("Olá");
        historico.guardar(editor.salvar());
        editor.escrever(", mundo");

        assertTrue(historico.desfazer(editor));

        assertEquals("Olá", editor.getTexto());
    }

    @Test
    void deveRestaurarTodoOEstadoDoEditor() {
        editor.escrever("Título");
        historico.guardar(editor.salvar());
        editor.escrever(" alterado");
        editor.setTamanhoFonte(20);

        historico.desfazer(editor);

        assertEquals("Título", editor.getTexto());
        assertEquals(12, editor.getTamanhoFonte());
    }

    @Test
    void deveDesfazerVariasEtapasNaOrdemInversa() {
        historico.guardar(editor.salvar());
        editor.escrever("A");
        historico.guardar(editor.salvar());
        editor.escrever("B");
        historico.guardar(editor.salvar());
        editor.escrever("C");

        historico.desfazer(editor);
        assertEquals("AB", editor.getTexto());
        historico.desfazer(editor);
        assertEquals("A", editor.getTexto());
        historico.desfazer(editor);
        assertEquals("", editor.getTexto());
    }

    @Test
    void naoDeveAlterarEstadoGuardadoComEdicoesPosteriores() {
        editor.escrever("Rascunho");
        EstadoEditor estado = editor.salvar();
        editor.escrever(" final");

        editor.restaurar(estado);

        assertEquals("Rascunho", editor.getTexto());
    }

    @Test
    void deveInformarQuandoNaoHaEstadoParaRestaurar() {
        assertFalse(historico.desfazer(editor));
        assertEquals(0, historico.getTotalEstados());
    }
}
