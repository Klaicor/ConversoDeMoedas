package br.com.alura.litealura.service;

import br.com.alura.litealura.Model.AutorDado;
import br.com.alura.litealura.Model.LivroDado;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.io.IOException;
import java.net.URL;
import java.util.List;

public class BuscarDados {

    private ConsultarApi consultar = new ConsultarApi();
    private static final String BASE_URL = "https://gutendex.com/books/?search=";

    public AutorDado buscarAutor(String nome) {
        List<ObjectNode> autores = consultar.buscarAutoresCompletos(nome);

        if (autores.isEmpty()) {
            return null; // nenhum autor encontrado
        }

        ObjectNode primeiroAutor = autores.get(0);
        ObjectMapper mapper = new ObjectMapper();

        try {
            // Mapeia o JSON do primeiro autor para o record AutorDado
            return mapper.treeToValue(primeiroAutor, AutorDado.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public LivroDado buscarLivroPorTitulo(String titulo) {
        ObjectMapper mapper = new ObjectMapper();
        String url = BASE_URL + titulo.replace(" ", "%20");

        try {
            // Faz a requisição à API e lê o JSON
            JsonNode rootNode = mapper.readTree(new URL(url));
            JsonNode results = rootNode.path("results");

            if (results.isArray() && results.size() > 0) {
                JsonNode primeiroLivro = results.get(0);
                // Mapeia o JSON do primeiro livro para o record Livro
                LivroDado livro = mapper.treeToValue(primeiroLivro, LivroDado.class);
                return livro;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return null; // não encontrou nenhum livro
    }
}

