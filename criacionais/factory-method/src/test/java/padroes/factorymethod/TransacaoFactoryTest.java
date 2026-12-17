package padroes.factorymethod;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TransacaoFactoryTest {

    @Test
    void deveRetornarExcecaoParaTransacaoInexistente() {
        try {
            // tenta instanciar uma transacao que nao existe no pacote
            ITransacao transacao = TransacaoFactory.obterTransacao("Ted");
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Transação inexistente", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaTransacaoInvalida() {
        try {
            // tenta instanciar uma classe existente que nao implementa itransacao
            ITransacao transacao = TransacaoFactory.obterTransacao("Emprestimo");
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Transação inválida", e.getMessage());
        }
    }
}
