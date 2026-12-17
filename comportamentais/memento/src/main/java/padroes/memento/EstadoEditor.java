package padroes.memento;

public class EstadoEditor {

    private final String texto;
    private final int tamanhoFonte;

    EstadoEditor(String texto, int tamanhoFonte) {
        this.texto = texto;
        this.tamanhoFonte = tamanhoFonte;
    }

    String getTexto() {
        return texto;
    }

    int getTamanhoFonte() {
        return tamanhoFonte;
    }
}
