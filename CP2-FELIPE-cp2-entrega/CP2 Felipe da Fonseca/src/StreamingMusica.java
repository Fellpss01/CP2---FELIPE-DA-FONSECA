import java.util.ArrayList;
import java.util.Scanner;

public class StreamingMusica {

    static ArrayList<Musica> listaGeral = new ArrayList<>();
    // Instanciação inicializando com o construtor obrigatório
    static Usuario usuarioPrincipal = new Usuario("Usuario Default");

    static final String[] GENEROS_VALIDOS = {"Pop", "Rock", "Jazz", "Eletrônica", "Hip-Hop", "Clássica"};
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        adicionarMusicasTeste();

        int opcao;
        do {
            exibirMenu();
            opcao = lerOpcao();
            processarOpcao(opcao);
        } while (opcao != 0);

        System.out.println("\n Ate logo, " + usuarioPrincipal.getNome() + "!");
        scanner.close();
    }

    public static void exibirMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println(" SISTEMA DE STREAMING - CP3 (Refatorado) ");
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
        try {
            System.out.print("Titulo: ");
            String titulo = scanner.nextLine();

            System.out.print("Artista: ");
            String artista = scanner.nextLine();

            System.out.print("Duracao (s): ");
            int duracao = Integer.parseInt(scanner.nextLine());

            System.out.println("Escolha o genero (1-6):");
            for (int i = 0; i < GENEROS_VALIDOS.length; i++) {
                System.out.println((i + 1) + ". " + GENEROS_VALIDOS[i]);
            }
            int g = Integer.parseInt(scanner.nextLine());

            String genero = "";
            if (g >= 1 && g <= 6) {
                genero = GENEROS_VALIDOS[g - 1];
            }

            // A criação do objeto agora ocorre através do construtor, que acionará as validações
            Musica novaMusica = new Musica(titulo, artista, duracao, genero);
            listaGeral.add(novaMusica);
            System.out.println(" Musica cadastrada com sucesso!");

        } catch (IllegalArgumentException e) {
            System.out.println("\n[ERRO DE VALIDAÇÃO] Não foi possível cadastrar a música: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("\n[ERRO] Entrada inválida.");
        }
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
        usuarioPrincipal.criarPlaylist(nome); // O tratamento de erro foi colocado dentro do método
    }

    public static void gerenciarPlaylists() {
        System.out.println("\n--- MINHAS PLAYLISTS ---");
        usuarioPrincipal.listarPlaylists();

        if (usuarioPrincipal.getPlaylists().isEmpty()) return;

        System.out.print("Selecione o numero da playlist: ");
        try {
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
                    System.out.println("Música adicionada!");
                } else if (subOpcao == 2) {
                    p.listarMusicas();
                } else if (subOpcao == 3) {
                    p.listarMusicas();
                    System.out.print("Numero da musica para remover: ");
                    int removeIdx = Integer.parseInt(scanner.nextLine()) - 1;
                    p.removerMusica(removeIdx);
                    System.out.println("Música removida!");
                }
            } else {
                System.out.println("Playlist não encontrada.");
            }
        } catch (Exception e) {
            System.out.println("\n[ERRO] Operação inválida: " + e.getMessage());
        }
    }

    public static void exibirEstatisticas() {
        int total = listaGeral.size();
        int duracaoTotal = 0;
        for (Musica m : listaGeral) {
            duracaoTotal += m.getDuracaoSegundos(); // Acessando via Getter
        }

        System.out.println("Total: " + total + " musicas");
        System.out.println("Duracao Total: " + (duracaoTotal / 60) + " minutos");
    }

    public static void adicionarMusicasTeste() {
        // Agora usando os construtores
        Musica m1 = new Musica("Bohemian Rhapsody", "Queen", 354, "Rock");
        Musica m2 = new Musica("Billie Jean", "Michael Jackson", 293, "Pop");

        listaGeral.add(m1);
        listaGeral.add(m2);
    }
}