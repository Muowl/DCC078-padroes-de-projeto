package padroes.melodia;

import java.util.List;

public class Playlist {

    private final String nome;
    private final String descricao;
    private final boolean publica;
    private final List<Midia> midias;

    Playlist(String nome, String descricao, boolean publica, List<Midia> midias) {
        this.nome = nome;
        this.descricao = descricao;
        this.publica = publica;
        this.midias = List.copyOf(midias);
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public boolean isPublica() {
        return publica;
    }

    public List<Midia> getMidias() {
        return midias;
    }

    public int getDuracaoTotal() {
        int total = 0;
        for (Midia midia : midias) {
            total += midia.getDuracaoSegundos();
        }
        return total;
    }
}
