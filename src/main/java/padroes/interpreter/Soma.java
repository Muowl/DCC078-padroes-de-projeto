package padroes.interpreter;

public class Soma extends OperacaoBinaria {

    public Soma(Expressao esquerda, Expressao direita) {
        super(esquerda, direita);
    }

    @Override
    protected double aplicar(double a, double b) {
        return a + b;
    }
}
