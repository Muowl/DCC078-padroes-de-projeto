package br.ufjf.dcc.visitor;

public class RelatorioInventario implements AvaliadorAtivo {
    public String avaliar(Computador computador) { return "Computador " + computador.getPatrimonio() + ": " + computador.getMemoriaGb() + " GB de memoria"; }
    public String avaliar(Impressora impressora) { return "Impressora " + impressora.getPatrimonio() + ": " + impressora.getPaginasPorMinuto() + " paginas por minuto"; }
}
