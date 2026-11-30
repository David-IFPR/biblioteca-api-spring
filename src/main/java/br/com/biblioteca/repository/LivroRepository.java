package br.com.biblioteca.repository;

import br.com.biblioteca.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface LivroRepository extends JpaRepository<Livro, Long> {

    Optional<Livro> findByIsbn(String isbn);

    List<Livro> findByAutorId(Long autorId);

    boolean existsByAutorId(Long autorId);

    @Query("""
            SELECT l FROM Livro l
            WHERE (:titulo IS NULL OR LOWER(l.titulo) LIKE LOWER(CONCAT('%', :titulo, '%')))
              AND (:genero IS NULL OR LOWER(l.genero) LIKE LOWER(CONCAT('%', :genero, '%')))
              AND (:autor IS NULL OR LOWER(l.autor.nome) LIKE LOWER(CONCAT('%', :autor, '%')))
              AND (:disponivel IS NULL OR (:disponivel = TRUE AND l.quantidadeDisponivel > 0)
                   OR (:disponivel = FALSE AND l.quantidadeDisponivel = 0))
            """)
    List<Livro> buscarComFiltros(@Param("titulo") String titulo,
                                 @Param("genero") String genero,
                                 @Param("autor") String autor,
                                 @Param("disponivel") Boolean disponivel);
}
