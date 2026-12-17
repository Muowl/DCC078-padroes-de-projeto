package padroes.interpreter;

public class Subtracao extends OperacaoBinaria {

    public Subtracao(Expressao esquerda, Expressao direita) {
        super(esquerda, direita);
    }

    @Override
    protected double aplicar(double a, double b) {
        return a - b;
    }
}
