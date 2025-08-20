package br.com.alura.litealura.Model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record LivroDado(
        @JsonProperty("title") String titulo,
        @JsonProperty("authors") List<AutorDado> autores,
        @JsonProperty("languages") List<String> idiomas,
        @JsonProperty("download_count") Integer download
) {
    public AutorDado getAutor() {
        return autores != null && !autores.isEmpty() ? autores.get(0) : null;
    }

    public String getIdioma() {
        return idiomas != null && !idiomas.isEmpty() ? idiomas.get(0) : null;
    }
}
