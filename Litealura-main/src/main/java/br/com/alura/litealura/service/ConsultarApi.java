package br.com.alura.litealura.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class ConsultarApi {
    private static final String BASE_URL = "https://gutendex.com/books/?search=";

    public List<ObjectNode> buscarAutoresCompletos(String nomeAutor) {
        List<ObjectNode> autoresList = new ArrayList<>();
        ObjectMapper mapper = new ObjectMapper();
        String url = BASE_URL + nomeAutor.replace(" ", "%20"); // trata espaços

        try {
            JsonNode rootNode = mapper.readTree(new URL(url));
            JsonNode results = rootNode.path("results");

            for (JsonNode book : results) {
                JsonNode authors = book.path("authors");
                for (JsonNode author : authors) {
                    // converte JsonNode do autor para ObjectNode e adiciona à lista
                    autoresList.add((ObjectNode) author);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return autoresList;
    }

}
