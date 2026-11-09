package br.ufjf.dcc.visitor;

public class DiagnosticoAtualizacao implements AvaliadorAtivo {
    public String avaliar(Computador computador) { return computador.getMemoriaGb() < 8 ? "Ampliar memoria" : "Memoria adequada"; }
    public String avaliar(Impressora impressora) { return impressora.getPaginasPorMinuto() < 20 ? "Avaliar substituicao" : "Velocidade adequada"; }
}
