package com.biblioteca.repository;

import com.biblioteca.model.EstadoItem;
import com.biblioteca.model.ItemBiblioteca;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio base para todos los ítems de la biblioteca.
 * Hereda operaciones CRUD de JpaRepository.
 */
@Repository
public interface ItemBibliotecaRepository extends JpaRepository<ItemBiblioteca, Long> {

    Optional<ItemBiblioteca> findByCodigoCatalogo(String codigoCatalogo);

    List<ItemBiblioteca> findByEstado(EstadoItem estado);

    List<ItemBiblioteca> findByTituloContainingIgnoreCase(String titulo);

    boolean existsByCodigoCatalogo(String codigoCatalogo);

    @Query("SELECT i FROM ItemBiblioteca i WHERE TYPE(i) = :tipo")
    List<ItemBiblioteca> findByTipo(Class<?> tipo);
}
