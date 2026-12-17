# DCC078 - Padrões de Projeto

[![Testes](https://github.com/Muowl/DCC078-padroes-de-projeto/actions/workflows/testes.yml/badge.svg)](https://github.com/Muowl/DCC078-padroes-de-projeto/actions/workflows/testes.yml)
![Java](https://img.shields.io/badge/Java-11%2B-orange)
![JUnit 5](https://img.shields.io/badge/testes-JUnit%205-green)

**Aluno:** Felipe Lazzarini Cunha
**Disciplina:** DCC078 - Padrões de Projeto (UFJF)

Coleção das atividades da disciplina: **23 padrões de projeto do catálogo GoF** implementados em Java, cada um aplicado a um problema concreto, com testes JUnit 5 e diagrama de classes UML. No fim estão as atividades que combinam vários padrões e o trabalho final.

Cada pasta é um projeto Maven independente, com seu próprio README e diagrama. O histórico de commits dos repositórios originais foi preservado.

## Padrões criacionais

| Padrão | Exemplo | Projeto |
|---|---|---|
| Singleton | Configurações compartilhadas de uma biblioteca universitária | [criacionais/singleton](criacionais/singleton) |
| Factory Method | Transações financeiras (Pix, boleto, cartão) | [criacionais/factory-method](criacionais/factory-method) |
| Abstract Factory | Documentos médicos para consulta presencial e teleconsulta | [criacionais/abstract-factory](criacionais/abstract-factory) |
| Builder | Montagem de requisições HTTP | [criacionais/builder](criacionais/builder) |
| Prototype | Modelos de documentos clonáveis | [criacionais/prototype](criacionais/prototype) |

## Padrões estruturais

| Padrão | Exemplo | Projeto |
|---|---|---|
| Adapter | Gateways de pagamento com cartão e Pix | [estruturais/adapter](estruturais/adapter) |
| Bridge | Notificações de agendamento por e-mail ou SMS | [estruturais/bridge](estruturais/bridge) |
| Composite | Catálogo de produtos e kits | [estruturais/composite](estruturais/composite) |
| Decorator | Frete com seguro, rastreamento e entrega expressa | [estruturais/decorator](estruturais/decorator) |
| Facade | Agência de viagens com reservas simuladas | [estruturais/facade](estruturais/facade) |
| Flyweight | Sensores de monitoramento ambiental | [estruturais/flyweight](estruturais/flyweight) |
| Proxy | Proteção e cache no acesso a documentos | [estruturais/proxy](estruturais/proxy) |

## Padrões comportamentais

| Padrão | Exemplo | Projeto |
|---|---|---|
| Chain of Responsibility | Central de suporte de TI que repassa chamados por categoria | [comportamentais/chain-of-responsibility](comportamentais/chain-of-responsibility) |
| Command | Controle remoto de automação com desfazer | [comportamentais/command](comportamentais/command) |
| Interpreter | Fórmulas de folha de pagamento | [comportamentais/interpreter](comportamentais/interpreter) |
| Iterator | Painel de chamados de suporte | [comportamentais/iterator](comportamentais/iterator) |
| Mediator | Central que coordena cliente, estoque e pagamento | [comportamentais/mediator](comportamentais/mediator) |
| Memento | Editor de texto com histórico de estados | [comportamentais/memento](comportamentais/memento) |
| Observer | Acompanhamento de pedidos | [comportamentais/observer](comportamentais/observer) |
| State | Ciclo de vida de chamados de suporte | [comportamentais/state](comportamentais/state) |
| Strategy | Cálculo de frete | [comportamentais/strategy](comportamentais/strategy) |
| Template Method | Laudos de inspeções prediais elétricas e hidráulicas | [comportamentais/template-method](comportamentais/template-method) |
| Visitor | Inventário de ativos de TI | [comportamentais/visitor](comportamentais/visitor) |

## Integração de padrões

| Padrões | Exemplo | Projeto |
|---|---|---|
| Singleton + Factory Method + Abstract Factory | Contratos e procurações para pessoa física e jurídica | [integracoes/singleton-factory-abstract-factory](integracoes/singleton-factory-abstract-factory) |
| Strategy + Factory Method + Template Method + Singleton | Cálculo de média e aprovação de estudantes | [integracoes/strategy-factory-template-singleton](integracoes/strategy-factory-template-singleton) |
| State + Observer | Situação acadêmica do aluno e avisos da turma | [integracoes/state-observer](integracoes/state-observer) |

## Trabalho final: Melodia

[**trabalho-final/melodia**](trabalho-final/melodia): serviço simplificado de streaming de músicas e podcasts, com catálogo, playlists, importação de faixas externas, ordens de reprodução e avisos de lançamentos aos seguidores. Combina **Facade, Factory, Singleton, Builder, Adapter, Strategy e Observer**.

## Como executar

Requisitos: JDK 17 e Maven 3.

Para testar todos os projetos de uma vez, a partir da raiz:

```bash
mvn test
```

Para testar um projeto só:

```bash
cd comportamentais/memento
mvn test
```
