package br.com.streaming.modelo;

import br.com.streaming.servico.Reproduzivel;
import br.com.streaming.util.Validador;

public abstract class ItemReproducao implements Reproduzivel {
    private String titulo;

    public ItemReproducao(String titulo) {
        if (Validador.isTextoValido(titulo)) {
            this.titulo = titulo;
        } else {
            this.titulo = "Sem Título";
        }
    }

    public String getTitulo() {
        return titulo;
    }
}