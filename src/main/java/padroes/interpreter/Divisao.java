package padroes.interpreter;

public class Divisao extends OperacaoBinaria {

    public Divisao(Expressao esquerda, Expressao direita) {
        super(esquerda, direita);
    }

    @Override
    protected double aplicar(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Divisão por zero");
        }
        return a / b;
    }
}
