package padroes.memento;

import java.util.ArrayDeque;
import java.util.Deque;

public class Historico {

    private final Deque<EstadoEditor> estados = new ArrayDeque<>();

    public void guardar(EstadoEditor estado) {
        estados.push(estado);
    }

    public boolean desfazer(EditorTexto editor) {
        if (estados.isEmpty()) {
            return false;
        }
        editor.restaurar(estados.pop());
        return true;
    }

    public int getTotalEstados() {
        return estados.size();
    }
}
