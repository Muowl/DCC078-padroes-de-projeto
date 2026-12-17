package padroes.melodia;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class OrdemAlfabetica implements OrdemReproducao {

    @Override
    public List<Midia> ordenar(List<Midia> midias) {
        List<Midia> ordenadas = new ArrayList<>(midias);
        ordenadas.sort(Comparator.comparing(Midia::getTitulo));
        return ordenadas;
    }
}
