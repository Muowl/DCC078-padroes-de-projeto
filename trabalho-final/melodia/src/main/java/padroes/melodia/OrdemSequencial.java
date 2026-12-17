package padroes.melodia;

import java.util.ArrayList;
import java.util.List;

public class OrdemSequencial implements OrdemReproducao {

    @Override
    public List<Midia> ordenar(List<Midia> midias) {
        return new ArrayList<>(midias);
    }
}
