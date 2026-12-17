package padroes.facade;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AgenciaViagemTest {

    private final AgenciaViagem agencia = new AgenciaViagem(
            new ServicoVoo(), new ServicoHotel(), new ServicoTransfer());

    @Test
    void deveReservarPacoteCompleto() {
        List<String> reservas = agencia.reservarPacoteCompleto("Ana", "Lisboa", 5);

        assertEquals(List.of(
                "Voo reservado para Ana com destino a Lisboa",
                "Hotel reservado para Ana em Lisboa por 5 noites",
                "Transfer agendado para Ana no aeroporto de Lisboa"), reservas);
    }

    @Test
    void deveReservarPacoteEconomicoSemTransfer() {
        List<String> reservas = agencia.reservarPacoteEconomico("Bruno", "Recife", 3);

        assertEquals(List.of(
                "Voo reservado para Bruno com destino a Recife",
                "Hotel reservado para Bruno em Recife por 3 noites"), reservas);
    }

    @Test
    void deveRejeitarEstadiaSemNoites() {
        assertThrows(IllegalArgumentException.class,
                () -> agencia.reservarPacoteCompleto("Ana", "Lisboa", 0));
        assertThrows(IllegalArgumentException.class,
                () -> agencia.reservarPacoteEconomico("Ana", "Lisboa", -1));
    }

    @Test
    void deveManterSubsistemasUtilizaveisIndependentemente() {
        assertEquals("Voo reservado para Ana com destino a Porto",
                new ServicoVoo().reservar("Ana", "Porto"));
    }
}
