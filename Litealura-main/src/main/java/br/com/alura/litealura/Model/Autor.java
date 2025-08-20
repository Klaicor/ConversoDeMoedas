package br.com.alura.litealura.Model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import java.util.List;
import java.util.stream.Collectors;

@Entity
public class Autor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(unique = true)
    @JsonProperty("name")
    private String nome;

    @JsonProperty("birth_year")
    private Integer anoNascimento;

    @JsonProperty("death_year")
    private Integer anoFalecimento;

    // Relação OneToMany com Livro
    @OneToMany(mappedBy = "autor", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Livro> livros;

    public Autor() {}

    public Autor(String nome, Integer anoNascimento, Integer anoFalecimento) {
        this.nome = nome;
        this.anoNascimento = anoNascimento;
        this.anoFalecimento = anoFalecimento;
    }

    // getters e setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public Integer getAnoNascimento() { return anoNascimento; }
    public void setAnoNascimento(Integer anoNascimento) { this.anoNascimento = anoNascimento; }

    public Integer getAnoFalecimento() { return anoFalecimento; }
    public void setAnoFalecimento(Integer anoFalecimento) { this.anoFalecimento = anoFalecimento; }

    public List<Livro> getLivros() { return livros; }
    public void setLivros(List<Livro> livros) { this.livros = livros; }

    @Override
    public String toString() {
        return "--- Autor ---\n" +
                "-> Nome: " + getNome() +
                "\n-> Ano de nascimente: " + getAnoNascimento() +
                "\n-> Ano de morte: " + getAnoFalecimento() +
                "\n-> Livros: " + getLivros().stream()
                .map(Livro::getTitulo)  // pega só o título
                .collect(Collectors.joining(", "));
    }
}
