# DCC078 - Padrões de Projeto: Visitor

**Aluno:** Felipe Lazzarini Cunha

## Tema

O projeto representa um inventário de ativos de TI, com computadores e impressoras. O padrão Visitor permite gerar um relatório ou avaliar a necessidade de atualização de cada tipo de equipamento sem colocar essas operações nas classes dos ativos.

## Diagrama de Classes UML

![Diagrama de Classes UML](diagrama.png)

## Estrutura do Projeto

- `Ativo`: interface para receber um avaliador.
- `Computador` e `Impressora`: ativos que encaminham a avaliação ao método correspondente.
- `AvaliadorAtivo`: interface das operações para cada tipo de ativo.
- `RelatorioInventario` e `DiagnosticoAtualizacao`: visitantes que implementam as avaliações.
- `Inventario`: cliente que aplica um visitante à lista de ativos.

## Testes

Com JDK 11 ou superior e Maven:

```bash
mvn test
```
