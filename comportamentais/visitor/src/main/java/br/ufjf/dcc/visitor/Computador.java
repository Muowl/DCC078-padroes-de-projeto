package br.ufjf.dcc.visitor;

public class Computador implements Ativo {
    private final String patrimonio;
    private final int memoriaGb;
    public Computador(String patrimonio, int memoriaGb) { this.patrimonio = patrimonio; this.memoriaGb = memoriaGb; }
    public String getPatrimonio() { return patrimonio; }
    public int getMemoriaGb() { return memoriaGb; }
    public String aceitar(AvaliadorAtivo avaliador) { return avaliador.avaliar(this); }
}
