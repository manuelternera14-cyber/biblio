package com.biblioteca.repository;

import com.biblioteca.model.Dvd;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio específico para la entidad Dvd.
 */
@Repository
public interface DvdRepository extends JpaRepository<Dvd, Long> {

    List<Dvd> findByDirectorContainingIgnoreCase(String director);

    List<Dvd> findByGeneroIgnoreCase(String genero);

    List<Dvd> findByClasificacionEdadIgnoreCase(String clasificacionEdad);
}
