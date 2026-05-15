package br.com.streaming.modelo;

public class UsuarioFree extends Usuario {

    public UsuarioFree(String nome) {
        super(nome);
    }

    @Override
    public void escutar(Musica musica) {
        System.out.println("[Anúncio] Assine o plano Premium para ouvir sem interrupções!");
        musica.reproduzir();
        adicionarAoHistorico(musica);
    }
}