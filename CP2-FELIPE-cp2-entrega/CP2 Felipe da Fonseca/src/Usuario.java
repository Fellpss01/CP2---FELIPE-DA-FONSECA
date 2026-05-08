import java.util.ArrayList;


public class Usuario {
    protected String nome;
    protected String email;
    protected ArrayList<Playlist> playlists; // Atualizado para 'Playlist' genérico
    protected ArrayList<Musica> historicoReproducao;

    public Usuario(String nome, String email) {
        this.nome = nome;
        this.email = email;
        this.playlists = new ArrayList<>();
        this.historicoReproducao = new ArrayList<>();
    }

    public void reproduzirMusica(Musica musica) {
        System.out.println("🎵 Reproduzindo: " + musica.getTitulo());
        historicoReproducao.add(musica);
    }

    // Aplicação da palavra-chave 'final' exigida no checkpoint
    public final void exibirHistorico() {
        System.out.println("\n--- HISTÓRICO DE REPRODUÇÃO ---");
        if (historicoReproducao.isEmpty()) {
            System.out.println("Nenhuma música reproduzida ainda.");
            return;
        }
        for (Musica m : historicoReproducao) {
            m.exibir();
        }
    }

    public void criarPlaylist(String nome) {
        this.playlists.add(new PlaylistPersonalizada(nome));
        System.out.println("✅ Playlist criada com sucesso!");
    }

    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public ArrayList<Playlist> getPlaylists() { return playlists; }
    public ArrayList<Musica> getHistoricoReproducao() { return historicoReproducao; }
}