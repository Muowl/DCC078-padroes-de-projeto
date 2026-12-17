# DCC078 - Padroes de Projeto: Factory Method

**Aluno:** Felipe Lazzarini Cunha

## Tema
O tema escolhido e o **Processamento de Meios de Pagamento e Transacoes Financeiras**, contemplando diferentes tipos de operacoes bancarias:
- **Pix** (`TransacaoPix`)
- **Boleto Bancario** (`TransacaoBoleto`)
- **Cartao de Credito** (`TransacaoCartaoCredito`)

---

## Diagrama de Classes UML

![Diagrama de Classes UML](diagrama.png)

---

## Estrutura do Projeto

- `ITransacao`: interface comum que define os metodos `executar()` e `estornar()`.
- `TransacaoPix`: implementacao concreta para pagamentos instantaneos via Pix.
- `TransacaoBoleto`: implementacao concreta para compensacao de boletos bancarios.
- `TransacaoCartaoCredito`: implementacao concreta para cobrancas em cartao de credito.
- `TransacaoEmprestimo`: classe que nao implementa `ITransacao`, utilizada nos testes para garantir que a factory rejeite tipos invalidos.
- `TransacaoFactory`: factory responsavel pela instanciacao dinamica das classes de transacao via reflexao (`Class.forName`).
  - Lanca `IllegalArgumentException("Transação inexistente")` caso a classe solicitada nao seja encontrada.
  - Lanca `IllegalArgumentException("Transação inválida")` caso a classe encontrada nao implemente a interface `ITransacao`.
