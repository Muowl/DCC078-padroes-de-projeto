package padroes.factorymethod;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TransacaoCartaoCreditoTest {

    @Test
    void deveExecutarTransacaoCartaoCredito() {
        ITransacao transacao = TransacaoFactory.obterTransacao("CartaoCredito");
        assertEquals("Pagamento no cartao de credito aprovado", transacao.executar());
    }

    @Test
    void deveEstornarTransacaoCartaoCredito() {
        ITransacao transacao = TransacaoFactory.obterTransacao("CartaoCredito");
        assertEquals("Pagamento no cartao de credito estornado", transacao.estornar());
    }
}
