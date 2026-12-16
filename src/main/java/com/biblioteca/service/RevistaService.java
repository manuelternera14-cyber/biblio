package com.biblioteca.service;

import com.biblioteca.dto.RevistaRequestDTO;
import com.biblioteca.dto.RevistaResponseDTO;
import com.biblioteca.exception.RecursoNoEncontradoException;
import com.biblioteca.model.EstadoItem;
import com.biblioteca.model.Revista;
import com.biblioteca.repository.RevistaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RevistaService {

    private final RevistaRepository revistaRepository;

    public RevistaService(RevistaRepository revistaRepository) {
        this.revistaRepository = revistaRepository;
    }

    @Transactional(readOnly = true)
    public List<RevistaResponseDTO> listarTodas() {
        return revistaRepository.findAll().stream().map(RevistaResponseDTO::from).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public RevistaResponseDTO buscarPorId(Long id) {
        return RevistaResponseDTO.from(revistaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Revista", id)));
    }

    @Transactional(readOnly = true)
    public RevistaResponseDTO buscarPorIssn(String issn) {
        return RevistaResponseDTO.from(revistaRepository.findByIssn(issn)
                .orElseThrow(() -> new RecursoNoEncontradoException("Revista", "ISSN: " + issn)));
    }

    @Transactional(readOnly = true)
    public List<RevistaResponseDTO> buscarPorTematica(String tematica) {
        return revistaRepository.findByTematicaIgnoreCase(tematica).stream()
                .map(RevistaResponseDTO::from).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<RevistaResponseDTO> listarDisponibles() {
        return revistaRepository.findAll().stream()
                .filter(Revista::estaDisponible)
                .map(RevistaResponseDTO::from).collect(Collectors.toList());
    }

    @Transactional
    public RevistaResponseDTO crear(RevistaRequestDTO dto) {
        String issn = (dto.getIssn() == null || dto.getIssn().isBlank())
                ? "ISSN-" + System.currentTimeMillis()
                : dto.getIssn();

        String codigo = (dto.getCodigoCatalogo() == null || dto.getCodigoCatalogo().isBlank())
                ? "REV-" + System.currentTimeMillis()
                : dto.getCodigoCatalogo();

        LocalDate fecha = dto.getFechaPublicacion() != null ? dto.getFechaPublicacion() : LocalDate.now();

        Revista revista = new Revista(
                dto.getTitulo(), codigo, fecha,
                dto.getEditorial() != null ? dto.getEditorial() : "Sin editorial",
                dto.getNumeroEdicion() != null ? dto.getNumeroEdicion() : 1,
                issn, dto.getTematica()
        );
        return RevistaResponseDTO.from(revistaRepository.save(revista));
    }

    @Transactional
    public RevistaResponseDTO actualizar(Long id, RevistaRequestDTO dto) {
        Revista revista = revistaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Revista", id));

        revista.setTitulo(dto.getTitulo());
        if (dto.getCodigoCatalogo() != null) revista.setCodigoCatalogo(dto.getCodigoCatalogo());
        if (dto.getFechaPublicacion() != null) revista.setFechaPublicacion(dto.getFechaPublicacion());
        if (dto.getEditorial() != null) revista.setEditorial(dto.getEditorial());
        if (dto.getNumeroEdicion() != null) revista.setNumeroEdicion(dto.getNumeroEdicion());
        if (dto.getIssn() != null && !dto.getIssn().isBlank()) revista.setIssn(dto.getIssn());
        if (dto.getTematica() != null) revista.setTematica(dto.getTematica());

        return RevistaResponseDTO.from(revistaRepository.save(revista));
    }

    @Transactional
    public RevistaResponseDTO cambiarEstado(Long id, EstadoItem nuevoEstado) {
        Revista revista = revistaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Revista", id));
        revista.setEstado(nuevoEstado);
        return RevistaResponseDTO.from(revistaRepository.save(revista));
    }

    @Transactional
    public void eliminar(Long id) {
        if (!revistaRepository.existsById(id))
            throw new RecursoNoEncontradoException("Revista", id);
        revistaRepository.deleteById(id);
    }
}
