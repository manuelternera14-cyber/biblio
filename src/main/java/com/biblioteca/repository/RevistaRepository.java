package com.biblioteca.repository;

import com.biblioteca.model.Revista;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio específico para la entidad Revista.
 */
@Repository
public interface RevistaRepository extends JpaRepository<Revista, Long> {

    Optional<Revista> findByIssn(String issn);

    List<Revista> findByEditorialContainingIgnoreCase(String editorial);

    List<Revista> findByTematicaIgnoreCase(String tematica);

    boolean existsByIssn(String issn);
}
