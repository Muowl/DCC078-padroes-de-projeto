package padroes.singleton;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class ConfiguracoesBibliotecaTest {

    @Test
    void deveRetornarMesmaInstancia() {
        ConfiguracoesBiblioteca primeiraInstancia = ConfiguracoesBiblioteca.getInstance();
        ConfiguracoesBiblioteca segundaInstancia = ConfiguracoesBiblioteca.getInstance();

        assertSame(primeiraInstancia, segundaInstancia);
    }

    @Test
    void deveRetornarNomeBiblioteca() {
        ConfiguracoesBiblioteca.getInstance().setNomeBiblioteca("Biblioteca Central");

        assertEquals("Biblioteca Central", ConfiguracoesBiblioteca.getInstance().getNomeBiblioteca());
    }

    @Test
    void deveRetornarDiasDeEmprestimo() {
        ConfiguracoesBiblioteca.getInstance().setDiasEmprestimo(14);

        assertEquals(14, ConfiguracoesBiblioteca.getInstance().getDiasEmprestimo());
    }
}
