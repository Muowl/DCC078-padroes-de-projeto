package padroes.integracao;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EstudanteTest {

    @Test
    void deveCalcularMediaSimples() {
        assertEquals(7.0, MediaSimples.getInstance().calcular(4.0, 10.0), 0.0001);
    }

    @Test
    void deveCalcularMediaPonderadaComMaiorPesoNaSegundaNota() {
        assertEquals(8.0, MediaPonderada.getInstance().calcular(4.0, 10.0), 0.0001);
        assertEquals(6.0, MediaPonderada.getInstance().calcular(10.0, 4.0), 0.0001);
    }

    @Test
    void deveAprovarEscolarNoCorteComMediaSimplesPadrao() {
        Estudante estudante = new EstudanteEscolar("Ana", 8.0, 4.0);
        assertEquals("Aprovado", estudante.verificarAprovacao());
    }

    @Test
    void deveReprovarEscolarAbaixoDoCorte() {
        assertEquals("Reprovado", new EstudanteEscolar("Ana", 7.9, 4.0).verificarAprovacao());
    }

    @Test
    void deveAprovarGraduacaoNoCorteComMediaPonderadaPadrao() {
        assertEquals("Aprovado", new EstudanteGraduacao("Bruno", 5.0, 8.0).verificarAprovacao());
    }

    @Test
    void deveReprovarGraduacaoAbaixoDoCorte() {
        assertEquals("Reprovado", new EstudanteGraduacao("Bruno", 4.9, 8.0).verificarAprovacao());
    }

    @Test
    void deveUsarFactoryMethodDaModalidadeEscolar() {
        Estudante estudante = new EstudanteEscolar("Ana", 8.0, 4.0);
        assertSame(MediaSimples.getInstance(), estudante.criarCalculoMedia());
        assertEquals("Aprovado", estudante.verificarAprovacao());
        assertEquals("Reprovado", estudante.verificarAprovacao(MediaPonderada.getInstance()));
    }

    @Test
    void deveUsarFactoryMethodDaGraduacao() {
        Estudante estudante = new EstudanteGraduacao("Bruno", 5.0, 8.0);
        assertSame(MediaPonderada.getInstance(), estudante.criarCalculoMedia());
        assertEquals("Aprovado", estudante.verificarAprovacao());
        assertEquals("Reprovado", estudante.verificarAprovacao(MediaSimples.getInstance()));
    }

    @Test
    void deveTrocarEstrategiaPorChamadaSemAlterarPadraoOuNotas() {
        Estudante estudante = new EstudanteGraduacao("Bruno", 5.0, 8.0);
        assertEquals(6.5, estudante.calcularMedia(MediaSimples.getInstance()), 0.0001);
        assertEquals(7.0, estudante.calcularMedia(MediaPonderada.getInstance()), 0.0001);
        assertEquals("Reprovado", estudante.verificarAprovacao(MediaSimples.getInstance()));
        assertEquals("Aprovado", estudante.verificarAprovacao());
    }

    @Test
    void deveAceitarNovaEstrategiaSemAlterarEstudante() {
        Estudante estudante = new EstudanteGraduacao("Carla", 6.0, 8.0);
        CalculoMedia maiorNota = Math::max;
        assertEquals(8.0, estudante.calcularMedia(maiorNota), 0.0001);
        assertEquals("Aprovado", estudante.verificarAprovacao(maiorNota));
    }

    @Test
    void deveExecutarCalculoAntesDeConsultarCorteNoTemplate() {
        StringBuilder etapas = new StringBuilder();
        Estudante estudante = new Estudante("Teste", 6.0, 8.0) {
            @Override
            protected CalculoMedia criarCalculoMedia() {
                etapas.append("fabrica;");
                return (nota1, nota2) -> {
                    etapas.append("calculo;");
                    return MediaSimples.getInstance().calcular(nota1, nota2);
                };
            }

            @Override
            protected double getNotaCorte() {
                etapas.append("corte;");
                return 7.0;
            }
        };
        assertEquals("Aprovado", estudante.verificarAprovacao());
        assertEquals("fabrica;calculo;corte;", etapas.toString());
    }

    @Test
    void deveManterUmaInstanciaPorEstrategia() {
        assertSame(MediaSimples.getInstance(), MediaSimples.getInstance());
        assertSame(MediaPonderada.getInstance(), MediaPonderada.getInstance());
    }

    @Test
    void deveCompartilharSingletonSemMisturarNotasEntreEstudantes() {
        Estudante aprovado = new EstudanteGraduacao("Ana", 10.0, 10.0);
        Estudante reprovado = new EstudanteGraduacao("Bruno", 0.0, 0.0);
        assertSame(aprovado.criarCalculoMedia(), reprovado.criarCalculoMedia());
        assertEquals("Aprovado", aprovado.verificarAprovacao());
        assertEquals("Reprovado", reprovado.verificarAprovacao());
        assertEquals("Aprovado", aprovado.verificarAprovacao());
    }

    @Test
    void deveAceitarNotasFracionadas() {
        Estudante estudante = new EstudanteEscolar("Ana", 5.5, 6.5);
        assertEquals(6.0, estudante.calcularMedia(MediaSimples.getInstance()), 0.0001);
        assertEquals("Aprovado", estudante.verificarAprovacao());
    }

    @Test
    void devePreservarNomeDoEstudante() {
        assertEquals("Ana", new EstudanteEscolar("Ana", 6.0, 8.0).getNome());
    }

    @Test
    void deveRejeitarNomeAusente() {
        String[] nomes = {null, "", "   "};
        for (String nome : nomes) {
            assertThrows(IllegalArgumentException.class, () -> new EstudanteEscolar(nome, 6.0, 8.0));
        }
    }

    @Test
    void deveRejeitarNotasInvalidasNasDuasPosicoes() {
        double[] notas = {-0.1, 10.1, Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY};
        for (double nota : notas) {
            assertThrows(IllegalArgumentException.class, () -> new EstudanteEscolar("Ana", nota, 6.0));
            assertThrows(IllegalArgumentException.class, () -> new EstudanteGraduacao("Bruno", 6.0, nota));
        }
    }

    @Test
    void deveRejeitarEstrategiaNula() {
        Estudante estudante = new EstudanteEscolar("Ana", 6.0, 8.0);
        assertThrows(NullPointerException.class, () -> estudante.calcularMedia(null));
        assertThrows(NullPointerException.class, () -> estudante.verificarAprovacao(null));
    }
}
