package padroes.melodia;

import java.util.Random;

public class Main {

    public static void main(String[] args) {
        MelodiaFacade melodia = new MelodiaFacade();

        titulo("1. Cadastro no catálogo");
        melodia.cadastrar("musica", "Aurora", "Lia", 200);
        melodia.cadastrar("musica", "Maré", "Lia", 185);
        melodia.cadastrar("podcast", "Código Aberto", "Rui", 1800);
        System.out.println("Itens no catálogo: " + Catalogo.getInstancia().getTotal());

        titulo("2. Importação de outro serviço");
        Midia importada = melodia.importar(new FaixaExterna("Night Drive", "Kai", 215500));
        System.out.println(importada.descrever() + " (" + importada.getDuracaoSegundos() + " s)");

        titulo("3. Montagem de playlist");
        Playlist playlist = melodia.criarPlaylist("Foco", "Maré", "Night Drive", "Aurora", "Código Aberto");
        System.out.println(playlist.getNome() + ": " + playlist.getDuracaoTotal() + " segundos");

        titulo("4. Reprodução na ordem da playlist");
        melodia.tocar(playlist, new OrdemSequencial()).forEach(System.out::println);

        titulo("5. Reprodução em ordem alfabética");
        melodia.tocar(playlist, new OrdemAlfabetica()).forEach(System.out::println);

        titulo("6. Reprodução em ordem aleatória");
        melodia.tocar(playlist, new OrdemAleatoria(new Random())).forEach(System.out::println);

        titulo("7. Lançamento para seguidores");
        Artista lia = new Artista("Lia");
        Usuario ana = new Usuario("Ana");
        Usuario bruno = new Usuario("Bruno");
        ana.seguir(lia);
        bruno.seguir(lia);
        melodia.lancar(lia, "Horizonte", 210);
        ana.getNotificacoes().forEach(System.out::println);
        bruno.getNotificacoes().forEach(System.out::println);
    }

    private static void titulo(String texto) {
        System.out.println();
        System.out.println("== " + texto + " ==");
    }
}
