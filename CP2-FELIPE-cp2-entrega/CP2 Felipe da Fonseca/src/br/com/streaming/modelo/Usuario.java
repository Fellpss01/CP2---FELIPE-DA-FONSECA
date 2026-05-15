package br.com.streaming.modelo;

import java.util.ArrayList;
import java.util.List;

public abstract class Usuario {
    private String nome;
    private List<Playlist> playlists;
    private List<Musica> historicoReproducao;

    public Usuario(String nome) {
        this.nome = nome;
        this.playlists = new ArrayList<>();
        this.historicoReproducao = new ArrayList<>();
    }

    public String getNome() { return nome; }
    public List<Musica> getHistoricoReproducao() { return historicoReproducao; }

    public void adicionarPlaylist(Playlist playlist) {
        this.playlists.add(playlist);
    }

    protected void adicionarAoHistorico(Musica musica) {
        this.historicoReproducao.add(musica);
    }

    // Método abstrato que força as subclasses a definir o comportamento da conta
    public abstract void escutar(Musica musica);
}