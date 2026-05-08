import java.util.ArrayList;
import java.util.Scanner;


public class StreamingMusica {
    private static ArrayList<Musica> listaGeral = new ArrayList<>();

    // Lista polimórfica: aceita tanto UsuarioFree quanto UsuarioPremium
    static ArrayList<Usuario> usuarios = new ArrayList<>();
    static Usuario usuarioLogado = null;

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        adicionarMusicasTeste();

        int opcao;
        do {
            if (usuarioLogado == null) {
                exibirMenuPrincipal();
                opcao = lerOpcao();
                processarOpcaoPrincipal(opcao);
            } else {
                if (usuarioLogado instanceof UsuarioPremium) {
                    exibirMenuPremium();
                    opcao = lerOpcao();
                    processarOpcaoPremium(opcao);
                } else {
                    exibirMenuFree();
                    opcao = lerOpcao();
                    processarOpcaoFree(opcao);
                }
            }
        } while (opcao != 0 || usuarioLogado != null); // Permite fazer logout sem matar o app

        System.out.println("\n🎵 Encerrando o sistema. Até logo! 🎵");
        scanner.close();
    }

    // ================= MENUS =================

    public static void exibirMenuPrincipal() {
        System.out.println("\n=== SISTEMA DE STREAMING ===");
        System.out.println("1. Criar novo usuário");
        System.out.println("2. Login");
        System.out.println("3. Listar usuários");
        System.out.println("4. Estatísticas do Sistema");
        System.out.println("0. Sair");
        System.out.print("Escolha: ");
    }

    public static void exibirMenuFree() {
        System.out.println("\n--- Menu Free: " + usuarioLogado.getNome() + " ---");
        System.out.println("1. Reproduzir música");
        System.out.println("2. Ver histórico");
        System.out.println("3. Criar playlist (máx. 3)");
        System.out.println("4. Criar Playlist Automática");
        System.out.println("5. 💎 Fazer upgrade para Premium");
        System.out.println("0. Logout");
        System.out.print("Escolha: ");
    }

    public static void exibirMenuPremium() {
        System.out.println("\n--- Menu Premium: " + usuarioLogado.getNome() + " ---");
        System.out.println("1. Reproduzir música (Alta Qualidade)");
        System.out.println("2. Ver histórico");
        System.out.println("3. Criar playlist (ilimitado)");
        System.out.println("4. Criar Playlist Automática");
        System.out.println("5. Baixar música");
        System.out.println("6. Ver músicas baixadas");
        System.out.println("0. Logout");
        System.out.print("Escolha: ");
    }

    // ================= PROCESSAMENTO =================

    public static void processarOpcaoPrincipal(int opcao) {
        switch (opcao) {
            case 1: criarUsuario(); break;
            case 2: fazerLogin(); break;
            case 3: listarUsuarios(); break;
            case 4: exibirEstatisticas(); break;
            case 0: break;
            default: System.out.println("Opção inválida!");
        }
    }

    public static void processarOpcaoFree(int opcao) {
        switch (opcao) {
            case 1: reproduzirMenu(); break;
            case 2: usuarioLogado.exibirHistorico(); break;
            case 3: criarPlaylist(); break;
            case 4: gerarPlaylistAutomatica(); break;
            case 5: fazerUpgrade(); break;
            case 0: usuarioLogado = null; break; // Desloga o usuário
        }
    }

    public static void processarOpcaoPremium(int opcao) {
        switch (opcao) {
            case 1: reproduzirMenu(); break;
            case 2: usuarioLogado.exibirHistorico(); break;
            case 3: criarPlaylist(); break;
            case 4: gerarPlaylistAutomatica(); break;
            case 5: baixarMusicaMenu(); break;
            case 6: ((UsuarioPremium) usuarioLogado).listarMusicasBaixadas(); break;
            case 0: usuarioLogado = null; break; // Desloga o usuário
        }
    }

    // ================= FUNCIONALIDADES MULTI-USUÁRIO =================

    public static void criarUsuario() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.println("\nTipo de conta:\n1. Free\n2. Premium");
        System.out.print("Escolha: ");
        int tipo = lerOpcao();

        if (tipo == 1) {
            usuarios.add(new UsuarioFree(nome, email));
            System.out.println("✅ Usuário Free criado!");
        } else if (tipo == 2) {
            System.out.print("Plano (Mensal/Anual/Familiar): ");
            String plano = scanner.nextLine();
            usuarios.add(new UsuarioPremium(nome, email, plano));
            System.out.println("✅ Usuário Premium criado!");
        }
    }

    public static void fazerLogin() {
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado no sistema.");
            return;
        }
        listarUsuarios();
        System.out.print("\nEscolha o usuário (número): ");
        int idx = lerOpcao() - 1;

        if (idx >= 0 && idx < usuarios.size()) {
            usuarioLogado = usuarios.get(idx);
            String tipo = (usuarioLogado instanceof UsuarioPremium) ? "Premium" : "Free";
            System.out.println("✅ Login realizado: " + usuarioLogado.getNome() + " (" + tipo + ")");
        } else {
            System.out.println("Usuário inválido.");
        }
    }

    public static void listarUsuarios() {
        System.out.println("\nUsuários cadastrados:");
        for (int i = 0; i < usuarios.size(); i++) {
            Usuario u = usuarios.get(i);
            String tipo = (u instanceof UsuarioPremium) ? "Premium" : "Free";
            System.out.println((i + 1) + ". " + u.getNome() + " (" + tipo + ")");
        }
    }

    // ================= ESTATÍSTICAS (POLIMORFISMO E CASTING) =================

    public static void exibirEstatisticas() {
        int totalFree = 0, totalPremium = 0;
        int repFree = 0, repPremium = 0;
        int anunciosExibidos = 0;

        // Percorre o ArrayList polimórfico
        for (Usuario u : usuarios) {
            if (u instanceof UsuarioFree) {
                totalFree++;
                // Casting para acessar métodos específicos do UsuarioFree
                UsuarioFree uf = (UsuarioFree) u;
                repFree += uf.getContadorReproducoes();
                anunciosExibidos += uf.getAnunciosExibidos();
            } else if (u instanceof UsuarioPremium) {
                totalPremium++;
                UsuarioPremium up = (UsuarioPremium) u;
                repPremium += up.getHistoricoReproducao().size();
            }
        }

        int totalUsers = usuarios.size();
        int totalRep = repFree + repPremium;

        System.out.println("\n=== ESTATÍSTICAS DO SISTEMA ===");
        System.out.println("Total de usuários: " + totalUsers);
        System.out.println("- Free: " + totalFree + " usuários");
        System.out.println("- Premium: " + totalPremium + " usuários");

        System.out.println("\nReproduções totais: " + totalRep);
        if (totalRep > 0) {
            int pctFree = (repFree * 100) / totalRep;
            int pctPremium = (repPremium * 100) / totalRep;
            System.out.println("- Free: " + repFree + " reproduções (" + pctFree + "%)");
            System.out.println("- Premium: " + repPremium + " reproduções (" + pctPremium + "%)");
        }

        System.out.println("\nAnúncios exibidos: " + anunciosExibidos);
    }

    // ================= AÇÕES DO USUÁRIO =================

    public static void gerarPlaylistAutomatica() {
        System.out.println("\n=== PLAYLISTS AUTOMÁTICAS ===");
        System.out.println("1. Top 10 Mais Tocadas");
        System.out.println("2. Recomendadas para Você");
        System.out.println("3. Adicionadas Recentemente");
        System.out.print("Escolha: ");
        int esc = lerOpcao();

        String criterio = "";
        if(esc == 1) criterio = "Top 10 Mais Tocadas";
        else if(esc == 2) criterio = "Recomendadas para Você";
        else if(esc == 3) criterio = "Adicionadas Recentemente";
        else return;

        System.out.println("🤖 Gerando playlist \"" + criterio + "\"...");
        PlaylistAutomatica pa = new PlaylistAutomatica(criterio, criterio);
        pa.atualizar(listaGeral);
        usuarioLogado.getPlaylists().add(pa);
        System.out.println("✅ Playlist criada com " + pa.musicas.size() + " músicas!");
    }

    public static void reproduzirMenu() {
        listarCatalogo();
        System.out.print("Número da música para reproduzir: ");
        int idx = lerOpcao() - 1;
        if (idx >= 0 && idx < listaGeral.size()) {
            usuarioLogado.reproduzirMusica(listaGeral.get(idx));
        }
    }

    public static void baixarMusicaMenu() {
        listarCatalogo();
        System.out.print("Número da música para baixar: ");
        int idx = lerOpcao() - 1;
        if (idx >= 0 && idx < listaGeral.size()) {
            ((UsuarioPremium) usuarioLogado).baixarMusica(listaGeral.get(idx));
        }
    }

    public static void criarPlaylist() {
        System.out.print("Nome da playlist: ");
        String nome = scanner.nextLine();
        usuarioLogado.criarPlaylist(nome);
    }

    public static void fazerUpgrade() {
        System.out.println("\n💎 Fazendo upgrade para Premium...");
        System.out.print("Escolha o plano (Mensal/Anual/Familiar): ");
        String plano = scanner.nextLine();

        UsuarioPremium novoUsuario = new UsuarioPremium(usuarioLogado.getNome(), usuarioLogado.getEmail(), plano);
        // Transfere os dados (casting seguro pois sabemos que é Free neste menu)
        novoUsuario.historicoReproducao = usuarioLogado.historicoReproducao;
        novoUsuario.playlists = usuarioLogado.playlists;

        // Substitui na lista geral de usuários do sistema
        usuarios.set(usuarios.indexOf(usuarioLogado), novoUsuario);
        usuarioLogado = novoUsuario;
        System.out.println("✅ Upgrade concluído! Aproveite o Premium.");
    }

    public static void listarCatalogo() {
        System.out.println("\n--- CATÁLOGO DE MÚSICAS ---");
        for (int i = 0; i < listaGeral.size(); i++) {
            System.out.print((i + 1) + ". ");
            listaGeral.get(i).exibir();
        }
    }

    public static int lerOpcao() {
        try { return Integer.parseInt(scanner.nextLine()); }
        catch (NumberFormatException e) { return -1; }
    }

    public static void adicionarMusicasTeste() {
        listaGeral.add(new Musica("Bohemian Rhapsody", "Queen", 354, "Rock"));
        listaGeral.add(new Musica("Billie Jean", "Michael Jackson", 293, "Pop"));
        listaGeral.add(new Musica("Blinding Lights", "The Weeknd", 200, "Pop"));
        listaGeral.add(new Musica("Hotel California", "Eagles", 390, "Rock"));
        listaGeral.add(new Musica("Water", "Tyla", 200, "Pop")); // Bônus pra sua playlist!
    }
}