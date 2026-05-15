package br.com.streaming.modelo;

import br.com.streaming.servico.Baixavel;

public class UsuarioPremium extends Usuario implements Baixavel {

    public UsuarioPremium(String nome) {
        super(nome);
    }

    @Override
    public void escutar(Musica musica) {
        System.out.println("[Premium] Áudio de Alta Fidelidade (Hi-Fi).");
        musica.reproduzir();
        adicionarAoHistorico(musica);
    }

    @Override
    public void baixarMusica(Musica musica) {
        System.out.println("A descarregar \"" + musica.getTitulo() + "\" para o modo offline...");
    }
}