package com.biblioteca.repository;

import com.biblioteca.model.EstadoPrestamo;
import com.biblioteca.model.Prestamo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Repositorio para la entidad Prestamo.
 */
@Repository
public interface PrestamoRepository extends JpaRepository<Prestamo, Long> {

    List<Prestamo> findByUsuarioId(Long usuarioId);

    List<Prestamo> findByItemId(Long itemId);

    List<Prestamo> findByEstado(EstadoPrestamo estado);

    Optional<Prestamo> findByItemIdAndEstado(Long itemId, EstadoPrestamo estado);

    boolean existsByItemIdAndEstado(Long itemId, EstadoPrestamo estado);

    @Query("SELECT p FROM Prestamo p WHERE p.estado = 'ACTIVO' AND p.fechaDevolucionEsperada < :hoy")
    List<Prestamo> findPrestamosVencidos(@Param("hoy") LocalDate hoy);

    @Query("SELECT p FROM Prestamo p WHERE p.usuario.id = :usuarioId AND p.estado = 'ACTIVO'")
    List<Prestamo> findPrestamosActivosPorUsuario(@Param("usuarioId") Long usuarioId);
}
