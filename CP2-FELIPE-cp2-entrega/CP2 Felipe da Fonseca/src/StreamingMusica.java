import java.util.ArrayList;
import java.util.Scanner;

public class StreamingMusica {

    static ArrayList<Musica> listaGeral = new ArrayList<>();
    static Usuario usuarioPrincipal; // Fica dinâmico agora

    static final String[] GENEROS_VALIDOS = {"Pop", "Rock", "Jazz", "Eletrônica", "Hip-Hop", "Clássica"};
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        adicionarMusicasTeste();
        registarUtilizador(); // Inicia com o registo

        int opcao;
        do {
            exibirMenu();
            opcao = lerOpcao();
            processarOpcao(opcao);
        } while (opcao != 0);

        System.out.println("\n Até logo, " + usuarioPrincipal.getNome() + "!");
        scanner.close();
    }

    public static void registarUtilizador() {
        System.out.println("=".repeat(50));
        System.out.println(" BEM-VINDO AO SISTEMA DE STREAMING ");
        System.out.println("=".repeat(50));
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.println("\nTipo de conta:");
        System.out.println("1. Free");
        System.out.println("2. Premium");
        System.out.print("Escolha: ");
        int tipo = lerOpcao();

        if (tipo == 2) {
            System.out.print("Plano (Mensal, Anual, Familiar): ");
            String plano = scanner.nextLine();
            usuarioPrincipal = new UsuarioPremium(nome, email, plano);
            System.out.println("✅ Conta Premium criada!");
        } else {
            usuarioPrincipal = new UsuarioFree(nome, email);
            System.out.println("✅ Conta Free criada!");
        }
    }

    public static void exibirMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println(" SISTEMA DE STREAMING - CP3 (Refatorado) ");
        System.out.println("=".repeat(50));
        System.out.println("1. Cadastrar música");
        System.out.println("2. Listar todas as músicas");
        System.out.println("3. Buscar música");
        System.out.println("4. Criar playlist");
        System.out.println("5. Gerenciar playlists");
        System.out.println("6. Reproduzir música");
        System.out.println("7. Ver histórico de reprodução");
        System.out.println("8. Exibir estatísticas");
        System.out.println("9. Funcionalidades Premium (Descarregar/Ver)");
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
            case 6: reproduzirMusicaMenu(); break;
            case 7: usuarioPrincipal.exibirHistorico(); break;
            case 8: exibirEstatisticas(); break;
            case 9: funcoesPremiumMenu(); break;
        }
    }

    public static void reproduzirMusicaMenu() {
        if (listaGeral.isEmpty()) {
            System.out.println("Nenhuma música cadastrada no sistema.");
            return;
        }
        listarMusicas();
        System.out.print("\nNúmero da música que deseja reproduzir: ");
        int idx = lerOpcao() - 1;
        if (idx >= 0 && idx < listaGeral.size()) {
            usuarioPrincipal.reproduzirMusica(listaGeral.get(idx));
        } else {
            System.out.println("Música inválida.");
        }
    }

    public static void funcoesPremiumMenu() {
        if (usuarioPrincipal instanceof UsuarioPremium) {
            UsuarioPremium premium = (UsuarioPremium) usuarioPrincipal;
            System.out.println("\n--- PREMIUM ---");
            System.out.println("1. Descarregar música | 2. Ver músicas descarregadas");
            int op = lerOpcao();

            if (op == 1) {
                listarMusicas();
                System.out.print("\nNúmero da música para descarregar: ");
                int idx = lerOpcao() - 1;
                if (idx >= 0 && idx < listaGeral.size()) {
                    premium.baixarMusica(listaGeral.get(idx));
                } else {
                    System.out.println("Música inválida.");
                }
            } else if (op == 2) {
                premium.listarMusicasBaixadas();
            }
        } else {
            System.out.println("❌ Funcionalidade exclusiva para utilizadores Premium!");
        }
    }

}