package padroes.interpreter;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FormulaTest {

    private static final double DELTA = 0.001;

    private double calcular(String texto) {
        return new Formula(texto).calcular(Map.of());
    }

    @Test
    void deveInterpretarCadaOperacao() {
        assertEquals(8.0, calcular("6 + 2"), DELTA);
        assertEquals(4.0, calcular("6 - 2"), DELTA);
        assertEquals(12.0, calcular("6 * 2"), DELTA);
        assertEquals(3.0, calcular("6 / 2"), DELTA);
    }

    @Test
    void deveRespeitarPrecedencia() {
        assertEquals(14.0, calcular("2 + 3 * 4"), DELTA);
        assertEquals(1.0, calcular("5 - 8 / 2"), DELTA);
    }

    @Test
    void deveAssociarDaEsquerdaParaDireita() {
        assertEquals(3.0, calcular("10 - 4 - 3"), DELTA);
        assertEquals(2.0, calcular("20 / 5 / 2"), DELTA);
    }

    @Test
    void deveCalcularFormulaComVariaveisEmContextosDiferentes() {
        Formula formula = new Formula("salario + horas * valorHora - desconto");

        assertEquals(3100.0, formula.calcular(Map.of(
                "salario", 3000.0, "horas", 10.0, "valorHora", 25.0, "desconto", 150.0)), DELTA);
        assertEquals(2000.0, formula.calcular(Map.of(
                "salario", 2000.0, "horas", 0.0, "valorHora", 25.0, "desconto", 0.0)), DELTA);
    }

    @Test
    void deveRejeitarVariavelSemValor() {
        Formula formula = new Formula("salario * 2");

        assertThrows(IllegalArgumentException.class, () -> formula.calcular(Map.of()));
    }

    @Test
    void deveRejeitarFormulaInvalida() {
        assertThrows(IllegalArgumentException.class, () -> new Formula(""));
        assertThrows(IllegalArgumentException.class, () -> new Formula("2 +"));
        assertThrows(IllegalArgumentException.class, () -> new Formula("2 3"));
        assertThrows(IllegalArgumentException.class, () -> new Formula("2 ^ 2"));
    }

    @Test
    void deveRejeitarDivisaoPorZero() {
        assertThrows(ArithmeticException.class, () -> calcular("1 / 0"));
    }
}
