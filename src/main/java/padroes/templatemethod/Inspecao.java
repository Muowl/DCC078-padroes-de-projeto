package padroes.templatemethod;

public abstract class Inspecao {
    private final String identificacao;

    protected Inspecao(String identificacao) {
        if (identificacao == null || identificacao.isBlank()) {
            throw new IllegalArgumentException("Identificacao obrigatoria");
        }
        this.identificacao = identificacao;
    }

    public final String emitirLaudo() {
        String tipo = getTipo();
        String resultado = avaliarCondicao();
        String orientacao = orientarManutencao();
        return "Inspecao " + tipo
                + " | Local: " + identificacao
                + " | Resultado: " + resultado
                + " | Orientacao: " + orientacao;
    }

    protected abstract String getTipo();

    protected abstract String avaliarCondicao();

    protected String orientarManutencao() {
        return "Manter revisoes periodicas";
    }
}
