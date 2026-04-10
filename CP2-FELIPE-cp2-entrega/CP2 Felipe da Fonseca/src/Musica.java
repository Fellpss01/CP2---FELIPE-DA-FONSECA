public class Musica {
    private String titulo;
    private String artista;
    private int duracaoSegundos;
    private String genero;

    // Construtor Completo
    public Musica(String titulo, String artista, int duracaoSegundos, String genero) {
        setTitulo(titulo);
        setArtista(artista);
        setDuracaoSegundos(duracaoSegundos);
        setGenero(genero);
    }

    // Sobrecarga de construtor usando this()
    public Musica(String titulo, String artista, int duracaoSegundos) {
        this(titulo, artista, duracaoSegundos, "Pop"); // Define um gênero padrão
    }

    public String getTitulo() { return titulo; }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("O título não pode ser nulo ou vazio.");
        }
        this.titulo = titulo.trim();
    }

    public String getArtista() { return artista; }

    public void setArtista(String artista) {
        if (artista == null || artista.trim().isEmpty()) {
            throw new IllegalArgumentException("O artista não pode ser nulo ou vazio.");
        }
        this.artista = artista.trim();
    }

    public int getDuracaoSegundos() { return duracaoSegundos; }

    public void setDuracaoSegundos(int duracaoSegundos) {
        if (duracaoSegundos <= 0 || duracaoSegundos >= 3600) {
            throw new IllegalArgumentException("A duração deve ser maior que 0 e menor que 3600 segundos (1 hora).");
        }
        this.duracaoSegundos = duracaoSegundos;
    }

    public String getGenero() { return genero; }

    public void setGenero(String genero) {
        if (genero == null || genero.trim().isEmpty()) {
            throw new IllegalArgumentException("O gênero não pode ser nulo ou vazio.");
        }

        String g = genero.trim();
        if (g.equalsIgnoreCase("Pop") || g.equalsIgnoreCase("Rock") ||
                g.equalsIgnoreCase("Jazz") || g.equalsIgnoreCase("Eletrônica") ||
                g.equalsIgnoreCase("Hip-Hop") || g.equalsIgnoreCase("Clássica")) {
            this.genero = g;
        } else {
            throw new IllegalArgumentException("Gênero inválido.");
        }
    }

    public void exibir() {
        System.out.printf("Titulo: %-20s | Artista: %-15s | Duracao: %s | Genero: %s%n",
                this.titulo, this.artista, getDuracaoFormatada(), this.genero);
    }

    public String getDuracaoFormatada() {
        int minutos = this.duracaoSegundos / 60;
        int segundos = this.duracaoSegundos % 60;
        return String.format("%02d:%02d", minutos, segundos);
    }

    public boolean contemTitulo(String busca) {
        return this.titulo.toLowerCase().contains(busca.toLowerCase());
    }

    public boolean contemArtista(String busca) {
        return this.artista.toLowerCase().contains(busca.toLowerCase());
    }
}