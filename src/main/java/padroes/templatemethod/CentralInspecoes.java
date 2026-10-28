package padroes.templatemethod;

import java.util.Objects;

public class CentralInspecoes {
    public String solicitarLaudo(Inspecao inspecao) {
        return Objects.requireNonNull(inspecao, "Inspecao obrigatoria").emitirLaudo();
    }
}
