# DCC078 - Padrões de Projeto: Integração Strategy, Factory Method, Template Method e Singleton

**Aluno:** Felipe Lazzarini Cunha

## Tema

O projeto calcula a média e verifica a aprovação de estudantes usando Strategy, Factory Method, Template Method e Singleton. Cada estudante tem duas notas de 0 a 10. No ensino escolar, o cálculo padrão é a média simples e a nota mínima para aprovação é 6. Na graduação, a média usa pesos 1 e 2 e a nota mínima é 7. Também é possível escolher outro cálculo ao verificar a aprovação.

## Diagrama de Classes UML

![Diagrama de Classes UML](diagrama.png)

## Estrutura do Projeto

- `Estudante`: organiza a verificação de aprovação com Template Method e usa uma Strategy para calcular a média. Declara o Factory Method `criarCalculoMedia()`.
- `EstudanteEscolar` e `EstudanteGraduacao`: definem a nota mínima e fornecem o cálculo padrão pelo Factory Method.
- `CalculoMedia`: interface das estratégias de cálculo da média.
- `MediaSimples` e `MediaPonderada`: implementam os cálculos. Cada uma usa Singleton para compartilhar uma única instância, acessada por `getInstance()`.
- `EstudanteTest`: testa a aprovação, a escolha do cálculo, os Singletons e as entradas inválidas.

## Testes

Com JDK 11 ou superior e Maven:

```bash
mvn test
```

## Referências

Exemplos do professor usados como referência: [Strategy](https://github.com/marcoaparaujo/padroes-projeto/tree/master/src/main/java/padroescomportamentais/strategy), [Template Method](https://github.com/marcoaparaujo/padroes-projeto/tree/master/src/main/java/padroescomportamentais/templatemethod), [Factory Method](https://github.com/marcoaparaujo/padroes-projeto/commit/3d9adcaf41fe70f83815b8486dfa6bd4979933e8) e [Singleton](https://github.com/marcoaparaujo/padroes-projeto/tree/master/src/main/java/padroescriacao/singleton).
