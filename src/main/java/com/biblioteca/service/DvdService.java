package com.biblioteca.service;

import com.biblioteca.dto.DvdRequestDTO;
import com.biblioteca.dto.DvdResponseDTO;
import com.biblioteca.exception.RecursoNoEncontradoException;
import com.biblioteca.model.Dvd;
import com.biblioteca.model.EstadoItem;
import com.biblioteca.repository.DvdRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DvdService {

    private final DvdRepository dvdRepository;

    public DvdService(DvdRepository dvdRepository) {
        this.dvdRepository = dvdRepository;
    }

    @Transactional(readOnly = true)
    public List<DvdResponseDTO> listarTodos() {
        return dvdRepository.findAll().stream().map(DvdResponseDTO::from).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public DvdResponseDTO buscarPorId(Long id) {
        return DvdResponseDTO.from(dvdRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("DVD", id)));
    }

    @Transactional(readOnly = true)
    public List<DvdResponseDTO> buscarPorDirector(String director) {
        return dvdRepository.findByDirectorContainingIgnoreCase(director).stream()
                .map(DvdResponseDTO::from).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<DvdResponseDTO> buscarPorGenero(String genero) {
        return dvdRepository.findByGeneroIgnoreCase(genero).stream()
                .map(DvdResponseDTO::from).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<DvdResponseDTO> listarDisponibles() {
        return dvdRepository.findAll().stream()
                .filter(Dvd::estaDisponible)
                .map(DvdResponseDTO::from).collect(Collectors.toList());
    }

    @Transactional
    public DvdResponseDTO crear(DvdRequestDTO dto) {
        String codigo = (dto.getCodigoCatalogo() == null || dto.getCodigoCatalogo().isBlank())
                ? "DVD-" + System.currentTimeMillis()
                : dto.getCodigoCatalogo();

        LocalDate fecha = dto.getFechaPublicacion() != null ? dto.getFechaPublicacion() : LocalDate.now();

        Dvd dvd = new Dvd(
                dto.getTitulo(), codigo, fecha,
                dto.getDirector(),
                dto.getDuracionMinutos(),
                dto.getGenero(),
                dto.getClasificacionEdad(),
                dto.getIdioma()
        );
        return DvdResponseDTO.from(dvdRepository.save(dvd));
    }

    @Transactional
    public DvdResponseDTO actualizar(Long id, DvdRequestDTO dto) {
        Dvd dvd = dvdRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("DVD", id));

        dvd.setTitulo(dto.getTitulo());
        dvd.setDirector(dto.getDirector());
        if (dto.getCodigoCatalogo() != null) dvd.setCodigoCatalogo(dto.getCodigoCatalogo());
        if (dto.getFechaPublicacion() != null) dvd.setFechaPublicacion(dto.getFechaPublicacion());
        if (dto.getDuracionMinutos() != null) dvd.setDuracionMinutos(dto.getDuracionMinutos());
        if (dto.getGenero() != null) dvd.setGenero(dto.getGenero());
        if (dto.getClasificacionEdad() != null) dvd.setClasificacionEdad(dto.getClasificacionEdad());
        if (dto.getIdioma() != null) dvd.setIdioma(dto.getIdioma());

        return DvdResponseDTO.from(dvdRepository.save(dvd));
    }

    @Transactional
    public DvdResponseDTO cambiarEstado(Long id, EstadoItem nuevoEstado) {
        Dvd dvd = dvdRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("DVD", id));
        dvd.setEstado(nuevoEstado);
        return DvdResponseDTO.from(dvdRepository.save(dvd));
    }

    @Transactional
    public void eliminar(Long id) {
        if (!dvdRepository.existsById(id))
            throw new RecursoNoEncontradoException("DVD", id);
        dvdRepository.deleteById(id);
    }
}
