package com.biblioteca.service;

import com.biblioteca.dto.LibroRequestDTO;
import com.biblioteca.dto.LibroResponseDTO;
import com.biblioteca.exception.RecursoNoEncontradoException;
import com.biblioteca.model.EstadoItem;
import com.biblioteca.model.Libro;
import com.biblioteca.repository.LibroRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LibroService {

    private final LibroRepository libroRepository;

    public LibroService(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }

    @Transactional(readOnly = true)
    public List<LibroResponseDTO> listarTodos() {
        return libroRepository.findAll().stream().map(LibroResponseDTO::from).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public LibroResponseDTO buscarPorId(Long id) {
        return LibroResponseDTO.from(libroRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Libro", id)));
    }

    @Transactional(readOnly = true)
    public LibroResponseDTO buscarPorIsbn(String isbn) {
        return LibroResponseDTO.from(libroRepository.findByIsbn(isbn)
                .orElseThrow(() -> new RecursoNoEncontradoException("Libro", "ISBN: " + isbn)));
    }

    @Transactional(readOnly = true)
    public List<LibroResponseDTO> buscarPorAutor(String autor) {
        return libroRepository.findByAutorContainingIgnoreCase(autor).stream()
                .map(LibroResponseDTO::from).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<LibroResponseDTO> buscarPorGenero(String genero) {
        return libroRepository.findByGeneroIgnoreCase(genero).stream()
                .map(LibroResponseDTO::from).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<LibroResponseDTO> listarDisponibles() {
        return libroRepository.findAll().stream()
                .filter(Libro::estaDisponible)
                .map(LibroResponseDTO::from).collect(Collectors.toList());
    }

    @Transactional
    public LibroResponseDTO crear(LibroRequestDTO dto) {
        // Genera valores por defecto para campos opcionales
        String isbn = (dto.getIsbn() == null || dto.getIsbn().isBlank())
                ? String.format("%013d", Math.abs((dto.getTitulo() + System.currentTimeMillis()).hashCode()) % 10000000000000L)
                : dto.getIsbn();

        String codigo = (dto.getCodigoCatalogo() == null || dto.getCodigoCatalogo().isBlank())
                ? "LIB-" + System.currentTimeMillis()
                : dto.getCodigoCatalogo();

        LocalDate fecha = dto.getFechaPublicacion() != null
                ? dto.getFechaPublicacion()
                : LocalDate.now();

        Libro libro = new Libro(
                dto.getTitulo(), codigo, fecha,
                dto.getAutor(), isbn,
                dto.getEditorial() != null ? dto.getEditorial() : "Sin editorial",
                dto.getNumeroPaginas(),
                dto.getGenero()
        );
        return LibroResponseDTO.from(libroRepository.save(libro));
    }

    @Transactional
    public LibroResponseDTO actualizar(Long id, LibroRequestDTO dto) {
        Libro libro = libroRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Libro", id));

        libro.setTitulo(dto.getTitulo());
        if (dto.getCodigoCatalogo() != null) libro.setCodigoCatalogo(dto.getCodigoCatalogo());
        if (dto.getFechaPublicacion() != null) libro.setFechaPublicacion(dto.getFechaPublicacion());
        libro.setAutor(dto.getAutor());
        if (dto.getIsbn() != null && !dto.getIsbn().isBlank()) libro.setIsbn(dto.getIsbn());
        if (dto.getEditorial() != null) libro.setEditorial(dto.getEditorial());
        if (dto.getNumeroPaginas() != null) libro.setNumeroPaginas(dto.getNumeroPaginas());
        if (dto.getGenero() != null) libro.setGenero(dto.getGenero());

        return LibroResponseDTO.from(libroRepository.save(libro));
    }

    @Transactional
    public LibroResponseDTO cambiarEstado(Long id, EstadoItem nuevoEstado) {
        Libro libro = libroRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Libro", id));
        libro.setEstado(nuevoEstado);
        return LibroResponseDTO.from(libroRepository.save(libro));
    }

    @Transactional
    public void eliminar(Long id) {
        if (!libroRepository.existsById(id))
            throw new RecursoNoEncontradoException("Libro", id);
        libroRepository.deleteById(id);
    }
}
