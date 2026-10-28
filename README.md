# DCC078 - Padrões de Projeto: Template Method

**Aluno:** Felipe Lazzarini Cunha

## Tema

O projeto representa a emissão de laudos de inspeções prediais elétricas e hidráulicas. O Template Method fixa a sequência de identificação da inspeção, avaliação e orientação de manutenção, permitindo que as subclasses definam os critérios de aprovação. A orientação padrão pode ser personalizada por um método gancho. As inspeções são simuladas a partir das condições informadas, e os laudos são retornados como texto.

## Diagrama de Classes UML

![Diagrama de Classes UML](diagrama.png)

## Estrutura do Projeto

- `Inspecao`: classe abstrata que define o método template `emitirLaudo()` e a orientação padrão de manutenção.
- `InspecaoEletrica`: avalia a conformidade do aterramento e personaliza a orientação de manutenção.
- `InspecaoHidraulica`: avalia a existência de vazamentos e utiliza a orientação padrão.
- `CentralInspecoes`: cliente que solicita o laudo por meio da abstração `Inspecao`.

## Testes

Com JDK 11 ou superior e Maven:

```bash
mvn test
```
