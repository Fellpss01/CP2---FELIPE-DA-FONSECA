
public class UsuarioFree extends Usuario {
    private static final int MAX_PLAYLISTS = 3;
    private int contadorReproducoes;
    private int anunciosExibidos; // Novo atributo para as estatísticas

    public UsuarioFree(String nome, String email) {
        super(nome, email);
        this.contadorReproducoes = 0;
        this.anunciosExibidos = 0;
    }

    @Override // Refatoração Obrigatória 1
    public void reproduzirMusica(Musica musica) {
        contadorReproducoes++;
        if (contadorReproducoes % 3 == 0) {
            exibirAnuncio();
        }
        super.reproduzirMusica(musica);
    }

    @Override // Refatoração Obrigatória 1
    public void criarPlaylist(String nome) {
        if (playlists.size() >= MAX_PLAYLISTS) {
            System.out.println("❌ Limite de playlists atingido!");
            System.out.println("💎 Assine Premium para playlists ilimitadas!");
            return;
        }
        super.criarPlaylist(nome);
    }

    private void exibirAnuncio() {
        anunciosExibidos++;
        System.out.println("\n==================================================");
        System.out.println("📢 ANÚNCIO: Assine Premium e ouça sem interrupções!");
        System.out.println("==================================================\n");
    }

    // Getters necessários para o Casting nas Estatísticas
    public int getContadorReproducoes() { return contadorReproducoes; }
    public int getAnunciosExibidos() { return anunciosExibidos; }
}