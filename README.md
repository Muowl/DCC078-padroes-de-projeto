# DCC078 - Padrões de Projeto: Interpreter

**Aluno:** Felipe Lazzarini Cunha

## Tema

O projeto representa o cálculo de valores de folha de pagamento a partir de fórmulas em texto, como `salario + horas * valorHora - desconto`. O Interpreter representa cada elemento da gramática como um objeto e avalia a árvore de expressões com os valores das variáveis. São aceitos números, variáveis e os operadores `+`, `-`, `*` e `/`, separados por espaços, com precedência de multiplicação e divisão e sem parênteses.

## Diagrama de Classes UML

![Diagrama de Classes UML](diagrama.png)

## Estrutura do Projeto

- `Expressao`: interface comum a todos os elementos da gramática.
- `Numero` e `Variavel`: expressões terminais.
- `OperacaoBinaria`: base das expressões não terminais.
- `Soma`, `Subtracao`, `Multiplicacao` e `Divisao`: operações concretas.
- `Formula`: cliente que converte o texto em uma árvore de expressões e a calcula.

## Testes

Com JDK 11 ou superior e Maven:

```bash
mvn test
```
