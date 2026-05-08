
public class Musica {
    private String titulo;
    private String artista;
    private int duracaoSegundos;
    private String genero;

    // Construtor Parametrizado
    public Musica(String titulo, String artista, int duracaoSegundos, String genero) {
        setTitulo(titulo);
        setArtista(artista);
        setDuracaoSegundos(duracaoSegundos);
        setGenero(genero);
    }

    // Getters e Setters com Validações
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) {
        if (titulo != null && !titulo.trim().isEmpty()) {
            this.titulo = titulo.trim();
        }
    }

    public String getArtista() { return artista; }
    public void setArtista(String artista) {
        if (artista != null && !artista.trim().isEmpty()) {
            this.artista = artista.trim();
        }
    }

    public int getDuracaoSegundos() { return duracaoSegundos; }
    public void setDuracaoSegundos(int duracaoSegundos) {
        if (duracaoSegundos > 0 && duracaoSegundos < 3600) {
            this.duracaoSegundos = duracaoSegundos;
        }
    }

    public String getGenero() { return genero; }
    public void setGenero(String genero) {
        String[] validos = {"Pop", "Rock", "Jazz", "Eletrônica", "Hip-Hop", "Clássica"};
        for (String v : validos) {
            if (v.equalsIgnoreCase(genero)) {
                this.genero = v; // Salva com a capitalização correta do array
                return;
            }
        }
    }

    public void exibir() {
        System.out.printf("Título: %-20s | Artista: %-15s | Duração: %s | Gênero: %s%n",
                this.titulo, this.artista, getDuracaoFormatada(), this.genero);
    }

    public String getDuracaoFormatada() {
        int minutos = this.duracaoSegundos / 60;
        int segundos = this.duracaoSegundos % 60;
        return String.format("%02d:%02d", minutos, segundos);
    }

    public boolean contemTitulo(String busca) {
        return this.titulo != null && this.titulo.toLowerCase().contains(busca.toLowerCase());
    }

    public boolean contemArtista(String busca) {
        return this.artista != null && this.artista.toLowerCase().contains(busca.toLowerCase());
    }
}