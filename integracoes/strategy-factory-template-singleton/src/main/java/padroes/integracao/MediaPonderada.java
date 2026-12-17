package padroes.integracao;

public final class MediaPonderada implements CalculoMedia {

    private static final MediaPonderada instancia = new MediaPonderada();

    private MediaPonderada() {
    }

    public static MediaPonderada getInstance() {
        return instancia;
    }

    @Override
    public double calcular(double nota1, double nota2) {
        return (nota1 + 2.0 * nota2) / 3.0;
    }
}
