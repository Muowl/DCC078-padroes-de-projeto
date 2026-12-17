# DCC078 - Padrões de Projeto: Trabalho Final

**Aluno:** Felipe Lazzarini Cunha

## Tema

Melodia é um serviço simplificado de streaming de músicas e podcasts. O sistema mantém um catálogo, importa faixas de um serviço externo, monta playlists, toca em diferentes ordens e avisa os seguidores quando um artista lança uma música. A reprodução e o serviço externo são simulados.

## Diagrama de Classes UML

![Diagrama de Classes UML](diagrama.png)

## Estrutura do Projeto

- `MelodiaFacade`: ponto de entrada com as operações do sistema.
- `Midia`, `Musica` e `Podcast`: conteúdos disponíveis no serviço.
- `MidiaFactory`: cria os conteúdos a partir do tipo informado.
- `Catalogo`: catálogo compartilhado por todo o sistema.
- `Playlist` e `PlaylistBuilder`: playlist e sua montagem.
- `FaixaExterna`, `FaixaImportavel` e `FaixaExternaAdapter`: importação de faixas de outro serviço.
- `Player`, `OrdemReproducao`, `OrdemSequencial`, `OrdemAlfabetica` e `OrdemAleatoria`: reprodução e escolha da ordem.
- `Artista` e `Usuario`: lançamentos e avisos aos seguidores.
- `Main`: roteiro de demonstração.

## Execução e Testes

Com JDK 11 ou superior e Maven:

```bash
mvn test
mvn compile
java "-Dfile.encoding=UTF-8" -cp target/classes padroes.melodia.Main
```
