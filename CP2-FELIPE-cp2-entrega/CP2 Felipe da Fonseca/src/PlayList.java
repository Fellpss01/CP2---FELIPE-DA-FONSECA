import java.util.ArrayList;


class Playlist {
    protected String nome;
    protected ArrayList<Musica> musicas = new ArrayList<>();

    public Playlist(String nome) {
        this.nome = nome;
    }

    public String getNome() { return nome; }

    public void adicionarMusica(Musica musica) {
        if (musica != null) {
            this.musicas.add(musica);
        }
    }

    public void reproduzir() {
        System.out.println("🎵 Reproduzindo playlist: " + nome);
        for (Musica m : musicas) {
            System.out.println(" ▶ " + m.getTitulo());
        }
    }

    public void listarMusicas() {
        System.out.println("\n--- Playlist: " + this.nome + " ---");
        if (musicas.isEmpty()) System.out.println("Playlist vazia.");
        for (int i = 0; i < musicas.size(); i++) {
            System.out.print((i + 1) + ". ");
            musicas.get(i).exibir();
        }
    }
}