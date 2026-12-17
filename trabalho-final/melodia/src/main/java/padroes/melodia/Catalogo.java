package padroes.melodia;

import java.util.ArrayList;
import java.util.List;

public class Catalogo {

    private static final Catalogo instancia = new Catalogo();

    private final List<Midia> midias = new ArrayList<>();

    private Catalogo() {
    }

    public static Catalogo getInstancia() {
        return instancia;
    }

    public void adicionar(Midia midia) {
        midias.add(midia);
    }

    public Midia buscar(String titulo) {
        for (Midia midia : midias) {
            if (midia.getTitulo().equalsIgnoreCase(titulo)) {
                return midia;
            }
        }
        throw new IllegalArgumentException("Mídia não encontrada: " + titulo);
    }

    public int getTotal() {
        return midias.size();
    }

    public void limpar() {
        midias.clear();
    }
}
