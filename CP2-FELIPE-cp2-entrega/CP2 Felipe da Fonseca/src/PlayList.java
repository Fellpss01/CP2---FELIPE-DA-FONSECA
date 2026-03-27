import java.util.ArrayList;

class PlayList {
    String nome;
    ArrayList<Musica> musicas = new ArrayList<>();

    void adicionarMusica(Musica musica) {
        this.musicas.add(musica);
    }

    // Remove elemento baseado no indice da colecao apos validacao de limites
    void removerMusica(int indice) {
        if (indice >= 0 && indice < this.musicas.size()) {
            this.musicas.remove(indice);
        }
    }

    void listarMusicas() {
        System.out.println("\n--- Playlist: " + this.nome + " ---");
        if (musicas.isEmpty()) System.out.println("Playlist vazia.");
        for (int i = 0; i < musicas.size(); i++) {
            System.out.print((i + 1) + ". ");
            musicas.get(i).exibir();
        }
    }

    // Calcula a somatoria da duracao de todos os itens da playlist
    int getDuracaoTotal() {
        int total = 0;
        for (Musica m : musicas) total += m.duracaoSegundos;
        return total;
    }

    int getQuantidadeMusicas() {
        return musicas.size();
    }
}