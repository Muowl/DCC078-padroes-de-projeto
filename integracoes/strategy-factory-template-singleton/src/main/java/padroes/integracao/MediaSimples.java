package padroes.integracao;

public final class MediaSimples implements CalculoMedia {

    private static final MediaSimples instancia = new MediaSimples();

    private MediaSimples() {
    }

    public static MediaSimples getInstance() {
        return instancia;
    }

    @Override
    public double calcular(double nota1, double nota2) {
        return (nota1 + nota2) / 2.0;
    }
}
