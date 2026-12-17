package padroes.memento;

public class EditorTexto {

    private String texto = "";
    private int tamanhoFonte = 12;

    public void escrever(String trecho) {
        texto += trecho;
    }

    public void setTamanhoFonte(int tamanhoFonte) {
        this.tamanhoFonte = tamanhoFonte;
    }

    public String getTexto() {
        return texto;
    }

    public int getTamanhoFonte() {
        return tamanhoFonte;
    }

    public EstadoEditor salvar() {
        return new EstadoEditor(texto, tamanhoFonte);
    }

    public void restaurar(EstadoEditor estado) {
        this.texto = estado.getTexto();
        this.tamanhoFonte = estado.getTamanhoFonte();
    }
}
