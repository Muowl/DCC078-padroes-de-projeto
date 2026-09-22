# DCC078 - Padrões de Projeto: Singleton

**Aluno:** Felipe Lazzarini Cunha

## Tema

O projeto representa as configurações compartilhadas de uma biblioteca universitária. A classe mantém uma única instância com o nome da biblioteca e a quantidade de dias de empréstimo.

## Diagrama de Classes UML

![Diagrama de Classes UML](diagrama.png)

## Estrutura do Projeto

- `ConfiguracoesBiblioteca`: classe Singleton com construtor privado e método estático `getInstance()`.
- A instância armazena o nome da biblioteca e os dias permitidos para empréstimo.

## Testes

Os testes verificam que existe uma única instância e que os valores de configuração são mantidos.

```bash
mvn test
```
