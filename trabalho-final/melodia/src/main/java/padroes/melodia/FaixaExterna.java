package padroes.melodia;

/** Formato entregue por um serviço de terceiros, que o sistema não controla. */
public class FaixaExterna {

    private final String trackName;
    private final String artistName;
    private final long durationMillis;

    public FaixaExterna(String trackName, String artistName, long durationMillis) {
        this.trackName = trackName;
        this.artistName = artistName;
        this.durationMillis = durationMillis;
    }

    public String getTrackName() {
        return trackName;
    }

    public String getArtistName() {
        return artistName;
    }

    public long getDurationMillis() {
        return durationMillis;
    }
}
