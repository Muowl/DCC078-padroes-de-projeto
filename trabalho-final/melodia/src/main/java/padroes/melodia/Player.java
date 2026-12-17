package padroes.melodia;

import java.util.ArrayList;
import java.util.List;

public class Player {

    private OrdemReproducao ordem = new OrdemSequencial();

    public void setOrdem(OrdemReproducao ordem) {
        this.ordem = ordem;
    }

    public List<String> tocar(Playlist playlist) {
        List<String> reproducao = new ArrayList<>();
        for (Midia midia : ordem.ordenar(playlist.getMidias())) {
            reproducao.add("Tocando " + midia.descrever());
        }
        return reproducao;
    }
}
