package br.com.streaming.modelo;

import br.com.streaming.util.FormatadorTempo;

public class Musica extends ItemReproducao {
    private String artista;
    private String genero;
    private int duracaoSegundos;
    private int contadorReproducoes;

    public Musica(String titulo, String artista, String genero, int duracaoSegundos) {
        super(titulo);
        this.artista = artista;
        this.genero = genero;
        this.duracaoSegundos = duracaoSegundos;
        this.contadorReproducoes = 0;
    }

    public String getArtista() { return artista; }
    public String getGenero() { return genero; }
    public int getContadorReproducoes() { return contadorReproducoes; }

    @Override
    public void reproduzir() {
        this.contadorReproducoes++;
        System.out.println("A tocar: " + getTitulo() + " - " + artista + " [" + FormatadorTempo.formatarSegundos(duracaoSegundos) + "]");
    }
}