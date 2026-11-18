# DCC078 - Padrões de Projeto: Composite

**Aluno:** Felipe Lazzarini Cunha

## Tema

O projeto representa o catálogo de uma loja de informática, em que produtos individuais e kits formados por outros itens são tratados da mesma forma. O Composite permite que um pedido calcule preço e quantidade de produtos sem distinguir um produto simples de um kit, inclusive kits dentro de kits.

## Diagrama de Classes UML

![Diagrama de Classes UML](diagrama.png)

## Estrutura do Projeto

- `ItemCatalogo`: interface comum a produtos e kits.
- `Produto`: elemento folha, com nome e preço.
- `Kit`: composição de itens do catálogo que aplica um desconto ao somatório dos preços.
- `Pedido`: cliente que calcula o total usando apenas `ItemCatalogo`.

## Testes

Com JDK 11 ou superior e Maven:

```bash
mvn test
```
