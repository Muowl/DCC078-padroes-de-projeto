package padroes.melodia;

import java.util.ArrayList;
import java.util.List;
import java.util.Observable;
import java.util.Observer;

public class Usuario implements Observer {

    private final String nome;
    private final List<String> notificacoes = new ArrayList<>();

    public Usuario(String nome) {
        this.nome = nome;
    }

    public void seguir(Artista artista) {
        artista.addObserver(this);
    }

    public void deixarDeSeguir(Artista artista) {
        artista.deleteObserver(this);
    }

    public List<String> getNotificacoes() {
        return notificacoes;
    }

    @Override
    public void update(Observable origem, Object lancamento) {
        Artista artista = (Artista) origem;
        Midia midia = (Midia) lancamento;
        notificacoes.add(nome + ", " + artista.getNome() + " lançou " + midia.getTitulo());
    }
}
