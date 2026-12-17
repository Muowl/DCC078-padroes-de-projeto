package padroes.melodia;

import java.util.ArrayList;
import java.util.List;

public class PlaylistBuilder {

    private String nome;
    private String descricao = "";
    private boolean publica = false;
    private final List<Midia> midias = new ArrayList<>();

    public PlaylistBuilder nome(String nome) {
        this.nome = nome;
        return this;
    }

    public PlaylistBuilder descricao(String descricao) {
        this.descricao = descricao;
        return this;
    }

    public PlaylistBuilder publica() {
        this.publica = true;
        return this;
    }

    public PlaylistBuilder adicionar(Midia midia) {
        this.midias.add(midia);
        return this;
    }

    public Playlist construir() {
        if (nome == null || nome.isBlank()) {
            throw new IllegalStateException("A playlist precisa de um nome");
        }
        return new Playlist(nome, descricao, publica, midias);
    }
}
