# DCC078 - Padrões de Projeto: Memento

**Aluno:** Felipe Lazzarini Cunha

## Tema

O projeto representa um editor de texto que permite desfazer edições. O Memento guarda uma cópia do estado do editor (texto e tamanho da fonte) sem expor seus atributos, e o histórico mantém essas cópias para restaurar o estado anterior.

## Diagrama de Classes UML

![Diagrama de Classes UML](diagrama.png)

## Estrutura do Projeto

- `EditorTexto`: originador que cria e restaura seu estado.
- `EstadoEditor`: memento imutável, cujo conteúdo só é acessível ao editor.
- `Historico`: zelador que guarda os mementos sem examinar seu conteúdo.

## Testes

Com JDK 11 ou superior e Maven:

```bash
mvn test
```
