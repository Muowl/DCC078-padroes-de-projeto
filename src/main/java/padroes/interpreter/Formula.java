package padroes.interpreter;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Map;

public class Formula {

    private final Expressao raiz;

    public Formula(String texto) {
        Deque<String> elementos = new ArrayDeque<>(Arrays.asList(texto.trim().split("\\s+")));
        raiz = lerExpressao(elementos);
        if (!elementos.isEmpty()) {
            throw new IllegalArgumentException("Operador esperado: " + elementos.peek());
        }
    }

    public double calcular(Map<String, Double> contexto) {
        return raiz.interpretar(contexto);
    }

    // expressao := termo (("+" | "-") termo)*
    private Expressao lerExpressao(Deque<String> elementos) {
        Expressao expressao = lerTermo(elementos);
        while ("+".equals(elementos.peek()) || "-".equals(elementos.peek())) {
            String operador = elementos.pop();
            Expressao direita = lerTermo(elementos);
            expressao = operador.equals("+")
                    ? new Soma(expressao, direita)
                    : new Subtracao(expressao, direita);
        }
        return expressao;
    }

    // termo := fator (("*" | "/") fator)*
    private Expressao lerTermo(Deque<String> elementos) {
        Expressao termo = lerFator(elementos);
        while ("*".equals(elementos.peek()) || "/".equals(elementos.peek())) {
            String operador = elementos.pop();
            Expressao direita = lerFator(elementos);
            termo = operador.equals("*")
                    ? new Multiplicacao(termo, direita)
                    : new Divisao(termo, direita);
        }
        return termo;
    }

    // fator := numero | variavel
    private Expressao lerFator(Deque<String> elementos) {
        String elemento = elementos.poll();
        if (elemento != null && elemento.matches("\\d+(\\.\\d+)?")) {
            return new Numero(Double.parseDouble(elemento));
        }
        if (elemento != null && elemento.matches("[a-zA-Z]\\w*")) {
            return new Variavel(elemento);
        }
        throw new IllegalArgumentException("Número ou variável esperado");
    }
}
