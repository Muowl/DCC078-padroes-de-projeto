package padroes.integracao;

public class EstudanteGraduacao extends Estudante {

    public EstudanteGraduacao(String nome, double nota1, double nota2) {
        super(nome, nota1, nota2);
    }

    @Override
    protected CalculoMedia criarCalculoMedia() {
        return MediaPonderada.getInstance();
    }

    @Override
    protected double getNotaCorte() {
        return 7.0;
    }
}
