package padroes.interpreter;

import java.util.Map;

public class Variavel implements Expressao {

    private final String nome;

    public Variavel(String nome) {
        this.nome = nome;
    }

    @Override
    public double interpretar(Map<String, Double> contexto) {
        Double valor = contexto.get(nome);
        if (valor == null) {
            throw new IllegalArgumentException("Variável sem valor: " + nome);
        }
        return valor;
    }
}
