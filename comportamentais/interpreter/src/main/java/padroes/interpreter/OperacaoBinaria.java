package padroes.interpreter;

import java.util.Map;

public abstract class OperacaoBinaria implements Expressao {

    private final Expressao esquerda;
    private final Expressao direita;

    protected OperacaoBinaria(Expressao esquerda, Expressao direita) {
        this.esquerda = esquerda;
        this.direita = direita;
    }

    @Override
    public double interpretar(Map<String, Double> contexto) {
        return aplicar(esquerda.interpretar(contexto), direita.interpretar(contexto));
    }

    protected abstract double aplicar(double a, double b);
}
