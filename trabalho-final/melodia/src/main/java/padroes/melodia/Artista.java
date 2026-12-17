package padroes.melodia;

import java.util.Observable;

public class Artista extends Observable {

    private final String nome;

    public Artista(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void anunciar(Midia lancamento) {
        setChanged();
        notifyObservers(lancamento);
    }
}
