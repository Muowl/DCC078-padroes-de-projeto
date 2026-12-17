package padroes.factorymethod;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TransacaoPixTest {

    @Test
    void deveExecutarTransacaoPix() {
        ITransacao transacao = TransacaoFactory.obterTransacao("Pix");
        assertEquals("Pix realizado com sucesso", transacao.executar());
    }

    @Test
    void deveEstornarTransacaoPix() {
        ITransacao transacao = TransacaoFactory.obterTransacao("Pix");
        assertEquals("Pix estornado com sucesso", transacao.estornar());
    }
}
