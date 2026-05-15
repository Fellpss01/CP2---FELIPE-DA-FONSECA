package br.com.streaming.modelo;

import java.util.ArrayList;
import java.util.List;

public class Playlist extends ItemReproducao {
    private List<Musica> musicas;

    public Playlist(String titulo) {
        super(titulo);
        this.musicas = new ArrayList<>();
    }

    public void adicionarMusica(Musica musica) {
        this.musicas.add(musica);
    }

    public List<Musica> getMusicas() {
        return musicas;
    }

    @Override
    public void reproduzir() {
        System.out.println("\n--- A iniciar Playlist: " + getTitulo() + " ---");
        for (Musica musica : musicas) {
            musica.reproduzir();
        }
        System.out.println("--- Fim da Playlist ---\n");
    }
}