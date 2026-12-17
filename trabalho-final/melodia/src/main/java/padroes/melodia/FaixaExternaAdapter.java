package padroes.melodia;

public class FaixaExternaAdapter implements FaixaImportavel {

    private final FaixaExterna faixa;

    public FaixaExternaAdapter(FaixaExterna faixa) {
        this.faixa = faixa;
    }

    @Override
    public String getTitulo() {
        return faixa.getTrackName();
    }

    @Override
    public String getAutor() {
        return faixa.getArtistName();
    }

    @Override
    public int getDuracaoSegundos() {
        return (int) (faixa.getDurationMillis() / 1000);
    }
}
