package padroes.templatemethod;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InspecaoTest {
    private final CentralInspecoes central = new CentralInspecoes();

    @Test
    void deveAprovarInspecaoEletricaComAterramentoConforme() {
        Inspecao inspecao = new InspecaoEletrica("Bloco A", true);
        assertEquals("Inspecao eletrica | Local: Bloco A | Resultado: Aprovado"
                + " | Orientacao: Manter revisoes periodicas", central.solicitarLaudo(inspecao));
    }

    @Test
    void deveReprovarInspecaoEletricaEPersonalizarOrientacao() {
        Inspecao inspecao = new InspecaoEletrica("Bloco B", false);
        assertEquals("Inspecao eletrica | Local: Bloco B | Resultado: Reprovado"
                + " | Orientacao: Regularizar o aterramento", central.solicitarLaudo(inspecao));
    }

    @Test
    void deveAprovarInspecaoHidraulicaSemVazamento() {
        Inspecao inspecao = new InspecaoHidraulica("Bloco C", false);
        assertEquals("Inspecao hidraulica | Local: Bloco C | Resultado: Aprovado"
                + " | Orientacao: Manter revisoes periodicas", central.solicitarLaudo(inspecao));
    }

    @Test
    void deveReprovarInspecaoHidraulicaComVazamento() {
        Inspecao inspecao = new InspecaoHidraulica("Bloco D", true);
        assertEquals("Inspecao hidraulica | Local: Bloco D | Resultado: Reprovado"
                + " | Orientacao: Manter revisoes periodicas", central.solicitarLaudo(inspecao));
    }

    @Test
    void deveExecutarEtapasNaOrdemDefinidaPeloTemplate() {
        List<String> etapas = new ArrayList<>();
        Inspecao inspecao = new Inspecao("Bloco E") {
            @Override
            protected String getTipo() {
                etapas.add("tipo");
                return "teste";
            }

            @Override
            protected String avaliarCondicao() {
                etapas.add("avaliacao");
                return "Aprovado";
            }

            @Override
            protected String orientarManutencao() {
                etapas.add("orientacao");
                return super.orientarManutencao();
            }
        };
        central.solicitarLaudo(inspecao);
        assertEquals(Arrays.asList("tipo", "avaliacao", "orientacao"), etapas);
    }

    @Test
    void deveRejeitarIdentificacaoNula() {
        assertThrows(IllegalArgumentException.class, () -> new InspecaoEletrica(null, true));
    }

    @Test
    void deveRejeitarIdentificacaoVazia() {
        assertThrows(IllegalArgumentException.class, () -> new InspecaoHidraulica("", false));
    }

    @Test
    void deveRejeitarIdentificacaoSomenteComEspacos() {
        assertThrows(IllegalArgumentException.class, () -> new InspecaoEletrica("   ", true));
    }

    @Test
    void deveRejeitarInspecaoNula() {
        assertThrows(NullPointerException.class, () -> central.solicitarLaudo(null));
    }
}
