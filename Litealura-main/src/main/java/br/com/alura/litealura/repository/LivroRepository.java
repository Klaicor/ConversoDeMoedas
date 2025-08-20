package br.com.alura.litealura.repository;

import br.com.alura.litealura.Model.Autor;
import br.com.alura.litealura.Model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LivroRepository extends JpaRepository<Livro, Long> {
    @Query("SELECT DISTINCT a FROM Autor a JOIN a.livros l WHERE l.idioma LIKE %:idioma%")
    List<Autor> findAutoresByIdiomaLivro(@Param("idioma") String idioma);
}
