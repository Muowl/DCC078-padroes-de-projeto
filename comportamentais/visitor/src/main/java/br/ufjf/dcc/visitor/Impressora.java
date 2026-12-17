package br.ufjf.dcc.visitor;

public class Impressora implements Ativo {
    private final String patrimonio;
    private final int paginasPorMinuto;
    public Impressora(String patrimonio, int paginasPorMinuto) { this.patrimonio = patrimonio; this.paginasPorMinuto = paginasPorMinuto; }
    public String getPatrimonio() { return patrimonio; }
    public int getPaginasPorMinuto() { return paginasPorMinuto; }
    public String aceitar(AvaliadorAtivo avaliador) { return avaliador.avaliar(this); }
}
