package com.biblioteca.service;

import com.biblioteca.dto.PrestamoRequestDTO;
import com.biblioteca.dto.PrestamoResponseDTO;
import com.biblioteca.exception.RecursoNoEncontradoException;
import com.biblioteca.exception.ReglaNegocioException;
import com.biblioteca.model.*;
import com.biblioteca.repository.ItemBibliotecaRepository;
import com.biblioteca.repository.PrestamoRepository;
import com.biblioteca.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio con la lógica de negocio central del sistema: los préstamos.
 *
 * Reglas de negocio implementadas:
 * 1. No se puede prestar un ítem que no está DISPONIBLE.
 * 2. No se puede prestar a un usuario inactivo.
 * 3. Un ítem solo puede tener un préstamo ACTIVO a la vez.
 * 4. Solo se puede devolver un préstamo que esté ACTIVO.
 * 5. Al crear un préstamo, el ítem pasa a PRESTADO.
 * 6. Al devolver, el ítem vuelve a DISPONIBLE.
 */
@Service
public class PrestamoService {

    private final PrestamoRepository prestamoRepository;
    private final UsuarioRepository usuarioRepository;
    private final ItemBibliotecaRepository itemRepository;

    public PrestamoService(PrestamoRepository prestamoRepository,
                           UsuarioRepository usuarioRepository,
                           ItemBibliotecaRepository itemRepository) {
        this.prestamoRepository = prestamoRepository;
        this.usuarioRepository = usuarioRepository;
        this.itemRepository = itemRepository;
    }

    // ── Consultas ─────────────────────────────────────────────────────────────

    @Transactional(readOnly = true)
    public List<PrestamoResponseDTO> listarTodos() {
        return prestamoRepository.findAll()
                .stream()
                .map(PrestamoResponseDTO::from)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public PrestamoResponseDTO buscarPorId(Long id) {
        Prestamo prestamo = prestamoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Préstamo", id));
        return PrestamoResponseDTO.from(prestamo);
    }

    @Transactional(readOnly = true)
    public List<PrestamoResponseDTO> listarPorUsuario(Long usuarioId) {
        if (!usuarioRepository.existsById(usuarioId)) {
            throw new RecursoNoEncontradoException("Usuario", usuarioId);
        }
        return prestamoRepository.findByUsuarioId(usuarioId)
                .stream()
                .map(PrestamoResponseDTO::from)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<PrestamoResponseDTO> listarActivos() {
        return prestamoRepository.findByEstado(EstadoPrestamo.ACTIVO)
                .stream()
                .map(PrestamoResponseDTO::from)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<PrestamoResponseDTO> listarVencidos() {
        return prestamoRepository.findPrestamosVencidos(LocalDate.now())
                .stream()
                .map(PrestamoResponseDTO::from)
                .collect(Collectors.toList());
    }

    // ── Escritura ─────────────────────────────────────────────────────────────

    /**
     * Registra un nuevo préstamo aplicando todas las reglas de negocio.
     */
    @Transactional
    public PrestamoResponseDTO crear(PrestamoRequestDTO dto) {
        // Validar que el usuario existe y está activo
        Usuario usuario = usuarioRepository.findById(dto.getUsuarioId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario", dto.getUsuarioId()));

        if (!usuario.isActivo()) {
            throw new ReglaNegocioException(
                    "El usuario '" + usuario.getNombreCompleto() + "' está inactivo y no puede realizar préstamos.");
        }

        // Validar que el ítem existe y está disponible
        ItemBiblioteca item = itemRepository.findById(dto.getItemId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Ítem", dto.getItemId()));

        if (!item.estaDisponible()) {
            throw new ReglaNegocioException(
                    "El ítem '" + item.getTitulo() + "' no está disponible. Estado actual: " + item.getEstado());
        }

        // Verificar que no existe un préstamo activo para este ítem (doble seguridad)
        if (prestamoRepository.existsByItemIdAndEstado(dto.getItemId(), EstadoPrestamo.ACTIVO)) {
            throw new ReglaNegocioException(
                    "El ítem '" + item.getTitulo() + "' ya tiene un préstamo activo registrado.");
        }

        // Crear el préstamo
        Prestamo prestamo = new Prestamo(usuario, item);
        prestamo.setObservaciones(dto.getObservaciones());

        // Actualizar el estado del ítem a PRESTADO
        item.setEstado(EstadoItem.PRESTADO);
        itemRepository.save(item);

        return PrestamoResponseDTO.from(prestamoRepository.save(prestamo));
    }

    /**
     * Registra la devolución de un ítem prestado.
     */
    @Transactional
    public PrestamoResponseDTO registrarDevolucion(Long prestamoId) {
        Prestamo prestamo = prestamoRepository.findById(prestamoId)
                .orElseThrow(() -> new RecursoNoEncontradoException("Préstamo", prestamoId));

        if (!EstadoPrestamo.ACTIVO.equals(prestamo.getEstado())) {
            throw new ReglaNegocioException(
                    "No se puede devolver el préstamo #" + prestamoId
                    + " porque su estado es: " + prestamo.getEstado());
        }

        // Registrar devolución
        prestamo.registrarDevolucion();

        // Devolver el ítem al estado DISPONIBLE
        ItemBiblioteca item = prestamo.getItem();
        item.setEstado(EstadoItem.DISPONIBLE);
        itemRepository.save(item);

        return PrestamoResponseDTO.from(prestamoRepository.save(prestamo));
    }

    /**
     * Actualiza el estado de préstamos vencidos en la base de datos.
     * Puede invocarse como tarea programada o desde un endpoint de administración.
     */
    @Transactional
    public int actualizarPrestamosVencidos() {
        List<Prestamo> vencidos = prestamoRepository.findPrestamosVencidos(LocalDate.now());
        vencidos.forEach(p -> p.setEstado(EstadoPrestamo.VENCIDO));
        prestamoRepository.saveAll(vencidos);
        return vencidos.size();
    }

    @Transactional
    public void eliminar(Long id) {
        Prestamo prestamo = prestamoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Préstamo", id));

        if (EstadoPrestamo.ACTIVO.equals(prestamo.getEstado())) {
            throw new ReglaNegocioException(
                    "No se puede eliminar un préstamo activo. Primero registre la devolución.");
        }
        prestamoRepository.deleteById(id);
    }
}
