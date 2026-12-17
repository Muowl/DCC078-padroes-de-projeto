package padroes.templatemethod;

public class InspecaoHidraulica extends Inspecao {
    private final boolean possuiVazamento;

    public InspecaoHidraulica(String identificacao, boolean possuiVazamento) {
        super(identificacao);
        this.possuiVazamento = possuiVazamento;
    }

    @Override
    protected String getTipo() {
        return "hidraulica";
    }

    @Override
    protected String avaliarCondicao() {
        return possuiVazamento ? "Reprovado" : "Aprovado";
    }
}
