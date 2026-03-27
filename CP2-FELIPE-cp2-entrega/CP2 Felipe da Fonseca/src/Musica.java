class Musica {
    String titulo;
    String artista;
    int duracaoSegundos;
    String genero;

    // Formata a saida dos dados em colunas alinhadas
    void exibir() {
        System.out.printf("Titulo: %-20s | Artista: %-15s | Duracao: %s | Genero: %s%n",
                this.titulo, this.artista, getDuracaoFormatada(), this.genero);
    }

    // Converte segundos para o formato de tempo MM:SS
    String getDuracaoFormatada() {
        int minutos = this.duracaoSegundos / 60;
        int segundos = this.duracaoSegundos % 60;
        return String.format("%02d:%02d", minutos, segundos);
    }

    // Metodos de comparacao de string ignorando case para busca textual
    boolean contemTitulo(String busca) {
        return this.titulo.toLowerCase().contains(busca.toLowerCase());
    }

    boolean contemArtista(String busca) {
        return this.artista.toLowerCase().contains(busca.toLowerCase());
    }
}