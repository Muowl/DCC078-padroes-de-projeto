package padroes.interpreter;

public class Multiplicacao extends OperacaoBinaria {

    public Multiplicacao(Expressao esquerda, Expressao direita) {
        super(esquerda, direita);
    }

    @Override
    protected double aplicar(double a, double b) {
        return a * b;
    }
}
