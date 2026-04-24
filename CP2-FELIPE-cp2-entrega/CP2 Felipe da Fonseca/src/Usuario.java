import java.util.ArrayList;
import java.util.List;

public class Usuario {
    protected String nome;
    protected String email;
    protected List<PlayList> playlists;
    protected List<Musica> historicoReproducao;

    public Usuario(String nome, String email) {
        setNome(nome);
        setEmail(email);
        this.playlists = new ArrayList<>();
        this.historicoReproducao = new ArrayList<>();
    }

    public String getNome() { return nome; }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do utilizador não pode ser nulo ou vazio.");
        }
        this.nome = nome.trim();
    }

    public String getEmail() { return email; }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<PlayList> getPlaylists() {
        return new ArrayList<>(playlists);
    }

    public void criarPlaylist(String nome) {
        try {
            PlayList nova = new PlayList(nome);
            this.playlists.add(nova);
            System.out.println("✅ Playlist '" + nome + "' criada!");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao criar playlist: " + e.getMessage());
        }
    }

    public PlayList getPlaylist(int indice) {
        if (indice >= 0 && indice < playlists.size()) {
            return playlists.get(indice);
        }
        return null;
    }

    public void listarPlaylists() {
        if (playlists.isEmpty()) System.out.println("Nenhuma playlist criada.");
        for (int i = 0; i < playlists.size(); i++) {
            System.out.println((i + 1) + ". " + playlists.get(i).getNome());
        }
    }

    public void reproduzirMusica(Musica musica) {
        System.out.println("🎵 A reproduzir: " + musica.getTitulo());
        historicoReproducao.add(musica);
    }

    public void exibirHistorico() {
        System.out.println("\n--- HISTÓRICO DE REPRODUÇÃO ---");
        if (historicoReproducao.isEmpty()) {
            System.out.println("Nenhuma música reproduzida ainda.");
            return;
        }
        for (Musica m : historicoReproducao) {
            m.exibir();
        }
    }
}