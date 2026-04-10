import java.util.ArrayList;
import java.util.List;

public class PlayList {
    private String nome;
    private List<Musica> musicas;

    public PlayList(String nome) {
        setNome(nome);
        this.musicas = new ArrayList<>();
    }

    public String getNome() { return nome; }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome da playlist não pode ser nulo ou vazio.");
        }
        this.nome = nome.trim();
    }

    public void adicionarMusica(Musica musica) {
        if (musica == null) {
            throw new IllegalArgumentException("Não é possível adicionar uma música nula.");
        }
        this.musicas.add(musica);
    }

    public void removerMusica(int indice) {
        if (indice < 0 || indice >= this.musicas.size()) {
            throw new IndexOutOfBoundsException("Índice inválido para remoção.");
        }
        this.musicas.remove(indice);
    }

    public void listarMusicas() {
        System.out.println("\n--- Playlist: " + this.nome + " ---");
        if (musicas.isEmpty()) System.out.println("Playlist vazia.");
        for (int i = 0; i < musicas.size(); i++) {
            System.out.print((i + 1) + ". ");
            musicas.get(i).exibir();
        }
    }

    public int getDuracaoTotal() {
        int total = 0;
        for (Musica m : musicas) total += m.getDuracaoSegundos();
        return total;
    }

    public int getQuantidadeMusicas() {
        return musicas.size();
    }
}