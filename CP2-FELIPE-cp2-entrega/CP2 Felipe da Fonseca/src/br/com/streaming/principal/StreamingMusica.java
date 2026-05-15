package br.com.streaming.principal;

import br.com.streaming.modelo.*;
import br.com.streaming.servico.GeradorRecomendacoes;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class StreamingMusica {
    private List<Musica> catalogoGeral = new ArrayList<>();
    private List<Usuario> usuarios = new ArrayList<>();

    public void adicionarMusicaAoCatalogo(Musica musica) {
        catalogoGeral.add(musica);
    }

    public void registarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    // --- Filtros e Buscas ---
    public List<Musica> buscarPorArtista(String nomeArtista) {
        return catalogoGeral.stream()
                .filter(m -> m.getArtista().toLowerCase().contains(nomeArtista.toLowerCase()))
                .collect(Collectors.toList());
    }

    // --- Estatísticas e Relatórios ---
    public void gerarRelatorioEstatisticas() {
        System.out.println("\n=============================================");
        System.out.println("          ESTATÍSTICAS DA PLATAFORMA         ");
        System.out.println("=============================================");
        System.out.println("Total de Músicas: " + catalogoGeral.size());
        System.out.println("Total de Utilizadores: " + usuarios.size());
        
        System.out.println("\n--- Top 3 Músicas Mais Ouvidas ---");
        catalogoGeral.stream()
                .sorted((m1, m2) -> Integer.compare(m2.getContadorReproducoes(), m1.getContadorReproducoes()))
                .limit(3)
                .forEach(m -> System.out.println(m.getTitulo() + " - " + m.getContadorReproducoes() + " reproduções"));
        System.out.println("=============================================\n");
    }

    public static void main(String[] args) {
        StreamingMusica plataforma = new StreamingMusica();

        // 1. Cadastrar Músicas (Tratando tempo e dados)
        Musica m1 = new Musica("Stairway to Heaven", "Led Zeppelin", "Rock", 482);
        Musica m2 = new Musica("Smells Like Teen Spirit", "Nirvana", "Rock", 301);
        Musica m3 = new Musica("Blinding Lights", "The Weeknd", "Pop", 200);
        Musica m4 = new Musica("Imagine", "John Lennon", "Pop", 183);

        plataforma.adicionarMusicaAoCatalogo(m1);
        plataforma.adicionarMusicaAoCatalogo(m2);
        plataforma.adicionarMusicaAoCatalogo(m3);
        plataforma.adicionarMusicaAoCatalogo(m4);

        // 2. Criar Múltiplos Usuários
        UsuarioPremium userPremium = new UsuarioPremium("Ana Silva");
        UsuarioFree userFree = new UsuarioFree("Carlos Mendes");

        plataforma.registarUsuario(userPremium);
        plataforma.registarUsuario(userFree);

        // 3. Testar Sistema de Reprodução
        System.out.println("=== TESTE DE REPRODUÇÃO ===");
        userPremium.escutar(m1);
        userPremium.escutar(m2);
        userFree.escutar(m3);
        userPremium.escutar(m1); // Ouvindo novamente para somar estatística

        // 4. Testar Downloads (Restrito a Premium)
        System.out.println("\n=== TESTE DE DOWNLOADS ===");
        userPremium.baixarMusica(m2);
        // userFree.baixarMusica() <- Não existe, pois UsuarioFree não implementa Baixavel

        // 5. Testar Sistema de Playlists Manuais
        System.out.println("\n=== TESTE DE PLAYLISTS ===");
        Playlist playlistRock = new Playlist("Clássicos do Rock");
        playlistRock.adicionarMusica(m1);
        playlistRock.adicionarMusica(m2);
        userPremium.adicionarPlaylist(playlistRock);
        playlistRock.reproduzir(); // Polimorfismo através de ItemReproducao

        // 6. Testar Recomendações Automáticas (Baseado no histórico do utilizador)
        System.out.println("=== TESTE DE RECOMENDAÇÕES ===");
        Playlist recomendada = GeradorRecomendacoes.gerarParaUsuario(userPremium, plataforma.catalogoGeral);
        recomendada.reproduzir();

        // 7. Buscas e Filtros
        System.out.println("=== TESTE DE BUSCA ===");
        System.out.println("Procurar por 'Led': ");
        plataforma.buscarPorArtista("Led").forEach(m -> System.out.println(" - " + m.getTitulo()));

        // 8. Relatório de Estatísticas e Histórico
        plataforma.gerarRelatorioEstatisticas();

        System.out.println("Histórico da Ana Silva:");
        userPremium.getHistoricoReproducao().forEach(m -> System.out.println("- " + m.getTitulo()));
    }
}