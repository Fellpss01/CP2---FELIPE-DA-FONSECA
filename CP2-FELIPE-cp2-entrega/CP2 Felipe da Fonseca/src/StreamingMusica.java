import java.util.ArrayList;
import java.util.Scanner;

public class StreamingMusica {

    // Armazenamento centralizado de todas as músicas cadastradas no sistema
    static ArrayList<Musica> listaGeral = new ArrayList<>();
    static Usuario usuarioPrincipal = new Usuario();

    static final String[] GENEROS_VALIDOS = {"Pop", "Rock", "Jazz", "Eletrônica", "Hip-Hop", "Clássica"};
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        usuarioPrincipal.nome = "Usuario";
        adicionarMusicasTeste();

        int opcao;
        do {
            exibirMenu();
            opcao = lerOpcao();
            processarOpcao(opcao);
        } while (opcao != 0);

        System.out.println("\n Ate logo, " + usuarioPrincipal.nome + "!");
        scanner.close();
    }

    public static void exibirMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println(" SISTEMA DE STREAMING - CP2 ");
        System.out.println("=".repeat(50));
        System.out.println("1. Cadastrar musica");
        System.out.println("2. Listar todas as musicas");
        System.out.println("3. Buscar musica");
        System.out.println("4. Criar playlist");
        System.out.println("5. Gerenciar playlists");
        System.out.println("6. Exibir estatisticas");
        System.out.println("0. Sair");
        System.out.print("Escolha: ");
    }

    // Realiza o parsing da entrada para evitar excecoes de formato numerico
    public static int lerOpcao() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static void processarOpcao(int opcao) {
        switch (opcao) {
            case 1: cadastrarMusica(); break;
            case 2: listarMusicas(); break;
            case 3: buscarMusica(); break;
            case 4: criarPlaylist(); break;
            case 5: gerenciarPlaylists(); break;
            case 6: exibirEstatisticas(); break;
        }
    }

    public static void cadastrarMusica() {
        Musica m = new Musica();
        System.out.print("Titulo: ");
        m.titulo = scanner.nextLine();
        System.out.print("Artista: ");
        m.artista = scanner.nextLine();
        System.out.print("Duracao (s): ");
        m.duracaoSegundos = Integer.parseInt(scanner.nextLine());

        System.out.println("Escolha o genero (1-6):");
        for (int i = 0; i < GENEROS_VALIDOS.length; i++) System.out.println((i + 1) + ". " + GENEROS_VALIDOS[i]);
        int g = Integer.parseInt(scanner.nextLine());
        m.genero = GENEROS_VALIDOS[g - 1];

        listaGeral.add(m);
        System.out.println(" Musica cadastrada!");
    }

    public static void listarMusicas() {
        System.out.println("\n--- TODAS AS MUSICAS ---");
        for (Musica m : listaGeral) m.exibir();
    }

    public static void buscarMusica() {
        System.out.print("Buscar por titulo ou artista: ");
        String busca = scanner.nextLine();
        for (Musica m : listaGeral) {
            if (m.contemTitulo(busca) || m.contemArtista(busca)) m.exibir();
        }
    }

    public static void criarPlaylist() {
        System.out.print("Nome da playlist: ");
        String nome = scanner.nextLine();
        usuarioPrincipal.criarPlaylist(nome);
        System.out.println(" Playlist '" + nome + "' criada!");
    }

    public static void gerenciarPlaylists() {
        System.out.println("\n--- MINHAS PLAYLISTS ---");
        usuarioPrincipal.listarPlaylists();
        if (usuarioPrincipal.playlists.isEmpty()) return;

        System.out.print("Selecione o numero da playlist: ");
        int idx = Integer.parseInt(scanner.nextLine()) - 1;
        PlayList p = usuarioPrincipal.getPlaylist(idx);

        if (p != null) {
            System.out.println("1. Adicionar musica | 2. Listar | 3. Remover | 0. Voltar");
            int subOpcao = Integer.parseInt(scanner.nextLine());
            if (subOpcao == 1) {
                listarMusicas();
                System.out.print("Numero da musica para adicionar: ");
                int mIdx = Integer.parseInt(scanner.nextLine()) - 1;
                p.adicionarMusica(listaGeral.get(mIdx));
            } else if (subOpcao == 2) {
                p.listarMusicas();
            }
        }
    }

    public static void exibirEstatisticas() {
        int total = listaGeral.size();
        int duracaoTotal = 0;
        for (Musica m : listaGeral) duracaoTotal += m.duracaoSegundos;

        System.out.println("Total: " + total + " musicas");
        System.out.println("Duracao Total: " + (duracaoTotal / 60) + " minutos");
    }

    // Popula a lista inicial para testes de funcionalidade
    public static void adicionarMusicasTeste() {
        Musica m1 = new Musica();
        m1.titulo = "Bohemian Rhapsody";
        m1.artista = "Queen";
        m1.duracaoSegundos = 354;
        m1.genero = "Rock";

        Musica m2 = new Musica();
        m2.titulo = "Billie Jean";
        m2.artista = "Michael Jackson";
        m2.duracaoSegundos = 293;
        m2.genero = "Pop";

        listaGeral.add(m1);
        listaGeral.add(m2);
    }
}