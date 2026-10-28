package padroes.templatemethod;

public class InspecaoEletrica extends Inspecao {
    private final boolean aterramentoConforme;

    public InspecaoEletrica(String identificacao, boolean aterramentoConforme) {
        super(identificacao);
        this.aterramentoConforme = aterramentoConforme;
    }

    @Override
    protected String getTipo() {
        return "eletrica";
    }

    @Override
    protected String avaliarCondicao() {
        return aterramentoConforme ? "Aprovado" : "Reprovado";
    }

    @Override
    protected String orientarManutencao() {
        return aterramentoConforme
                ? super.orientarManutencao()
                : "Regularizar o aterramento";
    }
}
