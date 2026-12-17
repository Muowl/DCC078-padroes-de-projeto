package padroes.interpreter;

import java.util.Map;

public class Numero implements Expressao {

    private final double valor;

    public Numero(double valor) {
        this.valor = valor;
    }

    @Override
    public double interpretar(Map<String, Double> contexto) {
        return valor;
    }
}
