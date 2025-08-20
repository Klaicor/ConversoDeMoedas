package br.com.alura.litealura.Model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

@Entity
public class Livro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    @JsonProperty("title")
    private String titulo;

    private String idioma;
    private Integer download;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "autor_id") // cria a coluna de relacionamento no banco
    private Autor autor;

    public Livro() {}

    public Livro(String titulo, String idioma, Integer download, Autor autor) {
        this.titulo = titulo;
        this.idioma = idioma;
        this.download = download;
        this.autor = autor;
    }

    // getters e setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public Integer getDownload() {
        return download;
    }

    public void setDownload(Integer download) {
        this.download = download;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    @Override
    public String toString() {
        return "--- Livro ---\n" +
                "-> Titulo: " + getTitulo() +
                "\n-> Autor: " + getAutor().getNome() +
                "\n-> Idioma: " + getIdioma() +
                "\n-> Download: " + getDownload();
    }
}
