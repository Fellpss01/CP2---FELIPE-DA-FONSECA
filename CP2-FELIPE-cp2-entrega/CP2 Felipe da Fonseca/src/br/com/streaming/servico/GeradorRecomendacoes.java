package br.com.streaming.servico;

import br.com.streaming.modelo.Musica;
import br.com.streaming.modelo.Playlist;
import br.com.streaming.modelo.Usuario;
import java.util.List;
import java.util.stream.Collectors;

public class GeradorRecomendacoes {
    
    public static Playlist gerarParaUsuario(Usuario usuario, List<Musica> catalogoGeral) {
        Playlist recomendacao = new Playlist("Recomendações Especiais");
        
        if (usuario.getHistoricoReproducao().isEmpty()) {
            return recomendacao; 
        }

        // Obtém o género da última música ouvida
        Musica ultimaOuvida = usuario.getHistoricoReproducao().get(usuario.getHistoricoReproducao().size() - 1);
        String generoFavorito = ultimaOuvida.getGenero();

        List<Musica> sugeridas = catalogoGeral.stream()
                .filter(m -> m.getGenero().equalsIgnoreCase(generoFavorito) && !m.equals(ultimaOuvida))
                .limit(5)
                .collect(Collectors.toList());

        sugeridas.forEach(recomendacao::adicionarMusica);
        return recomendacao;
    }
}