package padroes.melodia;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class OrdemAleatoria implements OrdemReproducao {

    private final Random sorteio;

    public OrdemAleatoria(Random sorteio) {
        this.sorteio = sorteio;
    }

    @Override
    public List<Midia> ordenar(List<Midia> midias) {
        List<Midia> embaralhadas = new ArrayList<>(midias);
        Collections.shuffle(embaralhadas, sorteio);
        return embaralhadas;
    }
}
