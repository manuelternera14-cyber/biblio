package com.biblioteca.repository;

import com.biblioteca.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio específico para la entidad Libro.
 */
@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {

    Optional<Libro> findByIsbn(String isbn);

    List<Libro> findByAutorContainingIgnoreCase(String autor);

    List<Libro> findByGeneroIgnoreCase(String genero);

    List<Libro> findByEditorialContainingIgnoreCase(String editorial);

    boolean existsByIsbn(String isbn);
}
