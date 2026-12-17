package padroes.integracao;

public class EstudanteEscolar extends Estudante {

    public EstudanteEscolar(String nome, double nota1, double nota2) {
        super(nome, nota1, nota2);
    }

    @Override
    protected CalculoMedia criarCalculoMedia() {
        return MediaSimples.getInstance();
    }

    @Override
    protected double getNotaCorte() {
        return 6.0;
    }
}
