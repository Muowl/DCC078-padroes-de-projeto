package padroes.integracao;

import java.util.Objects;

public abstract class Estudante {

    private final String nome;
    private final double nota1;
    private final double nota2;

    protected Estudante(String nome, double nota1, double nota2) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome obrigatorio");
        }
        validarNota(nota1);
        validarNota(nota2);
        this.nome = nome;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

    private static void validarNota(double nota) {
        if (!Double.isFinite(nota) || nota < 0 || nota > 10) {
            throw new IllegalArgumentException("Nota deve estar entre 0 e 10");
        }
    }

    public String getNome() {
        return nome;
    }

    public final double calcularMedia(CalculoMedia calculoMedia) {
        Objects.requireNonNull(calculoMedia, "Calculo de media obrigatorio");
        return calculoMedia.calcular(nota1, nota2);
    }

    public final String verificarAprovacao() {
        return verificarAprovacao(criarCalculoMedia());
    }

    // Template Method: calcula a media e aplica o corte definido pela modalidade.
    public final String verificarAprovacao(CalculoMedia calculoMedia) {
        double media = calcularMedia(calculoMedia);
        return media >= getNotaCorte() ? "Aprovado" : "Reprovado";
    }

    // Factory Method: cada modalidade fornece sua estrategia padrao.
    protected abstract CalculoMedia criarCalculoMedia();

    protected abstract double getNotaCorte();
}
