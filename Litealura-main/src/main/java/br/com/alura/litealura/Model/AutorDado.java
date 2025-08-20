package br.com.alura.litealura.Model;

import com.fasterxml.jackson.annotation.JsonProperty;

public record AutorDado(@JsonProperty("name") String nome,
                        @JsonProperty("birth_year") Integer anoNascimento,
                        @JsonProperty("death_year") Integer anoFalecimento) {
}
