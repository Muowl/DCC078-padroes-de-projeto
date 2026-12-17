# DCC078 - Padrões de Projeto: Facade

**Aluno:** Felipe Lazzarini Cunha

## Tema

O projeto representa uma agência de viagens que oferece pacotes combinando voo, hospedagem e transfer. O Facade expõe operações simples, como reservar um pacote completo ou econômico, e esconde a coordenação entre os serviços de reserva. As reservas são simuladas por mensagens de texto.

## Diagrama de Classes UML

![Diagrama de Classes UML](diagrama.png)

## Estrutura do Projeto

- `AgenciaViagem`: fachada que oferece os pacotes e coordena os subsistemas.
- `ServicoVoo`, `ServicoHotel` e `ServicoTransfer`: subsistemas responsáveis por cada tipo de reserva.

## Testes

Com JDK 11 ou superior e Maven:

```bash
mvn test
```
