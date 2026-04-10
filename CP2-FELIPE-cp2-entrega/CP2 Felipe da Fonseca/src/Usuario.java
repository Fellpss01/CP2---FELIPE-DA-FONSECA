import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private String nome;
    private List<PlayList> playlists;

    public Usuario(String nome) {
        setNome(nome);
        this.playlists = new ArrayList<>();
    }

    public String getNome() { return nome; }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do usuário não pode ser nulo ou vazio.");
        }
        this.nome = nome.trim();
    }

    // Retorna uma cópia da lista para proteger a referência original (encapsulamento)
    public List<PlayList> getPlaylists() {
        return new ArrayList<>(playlists);
    }

    public void criarPlaylist(String nome) {
        try {
            PlayList nova = new PlayList(nome);
            this.playlists.add(nova);
            System.out.println(" Playlist '" + nome + "' criada!");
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
}