package padroes.factorymethod;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TransacaoBoletoTest {

    @Test
    void deveExecutarTransacaoBoleto() {
        ITransacao transacao = TransacaoFactory.obterTransacao("Boleto");
        assertEquals("Boleto compensado com sucesso", transacao.executar());
    }

    @Test
    void deveEstornarTransacaoBoleto() {
        ITransacao transacao = TransacaoFactory.obterTransacao("Boleto");
        assertEquals("Boleto estornado com sucesso", transacao.estornar());
    }
}
