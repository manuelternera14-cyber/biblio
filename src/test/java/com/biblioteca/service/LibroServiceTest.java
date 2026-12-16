package com.biblioteca.service;

import com.biblioteca.dto.LibroRequestDTO;
import com.biblioteca.dto.LibroResponseDTO;
import com.biblioteca.exception.RecursoDuplicadoException;
import com.biblioteca.exception.RecursoNoEncontradoException;
import com.biblioteca.model.EstadoItem;
import com.biblioteca.model.Libro;
import com.biblioteca.repository.LibroRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

/**
 * Pruebas unitarias para LibroService.
 * Usa Mockito para aislar el servicio del repositorio.
 * Cobertura objetivo: ≥ 70% en la capa de servicio.
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("LibroService - Pruebas Unitarias")
class LibroServiceTest {

    @Mock
    private LibroRepository libroRepository;

    @InjectMocks
    private LibroService libroService;

    private Libro libroEjemplo;
    private LibroRequestDTO requestDTO;

    @BeforeEach
    void setUp() {
        libroEjemplo = new Libro(
                "El Quijote",
                "LIB-001",
                LocalDate.of(1605, 1, 1),
                "Miguel de Cervantes",
                "978-84-376-0494-7",
                "Alfaguara",
                863,
                "Clásico"
        );

        requestDTO = new LibroRequestDTO();
        requestDTO.setTitulo("El Quijote");
        requestDTO.setCodigoCatalogo("LIB-001");
        requestDTO.setFechaPublicacion(LocalDate.of(1605, 1, 1));
        requestDTO.setAutor("Miguel de Cervantes");
        requestDTO.setIsbn("978-84-376-0494-7");
        requestDTO.setEditorial("Alfaguara");
        requestDTO.setNumeroPaginas(863);
        requestDTO.setGenero("Clásico");
    }

    // ── listarTodos ───────────────────────────────────────────────────────────

    @Test
    @DisplayName("listarTodos: retorna lista de libros correctamente")
    void listarTodos_retornaListaLibros() {
        when(libroRepository.findAll()).thenReturn(List.of(libroEjemplo));

        List<LibroResponseDTO> resultado = libroService.listarTodos();

        assertThat(resultado).hasSize(1);
        assertThat(resultado.get(0).getTitulo()).isEqualTo("El Quijote");
        verify(libroRepository).findAll();
    }

    @Test
    @DisplayName("listarTodos: retorna lista vacía cuando no hay libros")
    void listarTodos_retornaListaVacia() {
        when(libroRepository.findAll()).thenReturn(List.of());

        List<LibroResponseDTO> resultado = libroService.listarTodos();

        assertThat(resultado).isEmpty();
    }

    // ── buscarPorId ───────────────────────────────────────────────────────────

    @Test
    @DisplayName("buscarPorId: retorna el libro cuando existe")
    void buscarPorId_retornaLibroExistente() {
        when(libroRepository.findById(1L)).thenReturn(Optional.of(libroEjemplo));

        LibroResponseDTO resultado = libroService.buscarPorId(1L);

        assertThat(resultado.getTitulo()).isEqualTo("El Quijote");
        assertThat(resultado.getAutor()).isEqualTo("Miguel de Cervantes");
        assertThat(resultado.getCategoria()).isEqualTo("Libro");
        assertThat(resultado.getDiasMaximoPrestamo()).isEqualTo(15);
    }

    @Test
    @DisplayName("buscarPorId: lanza RecursoNoEncontradoException cuando el libro no existe")
    void buscarPorId_lanzaExcepcionCuandoNoExiste() {
        when(libroRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> libroService.buscarPorId(99L))
                .isInstanceOf(RecursoNoEncontradoException.class)
                .hasMessageContaining("Libro")
                .hasMessageContaining("99");
    }

    // ── crear ─────────────────────────────────────────────────────────────────

    @Test
    @DisplayName("crear: guarda y retorna el libro correctamente")
    void crear_guardaLibroCorrectamente() {
        when(libroRepository.existsByIsbn(anyString())).thenReturn(false);
        when(libroRepository.findAll()).thenReturn(List.of());
        when(libroRepository.save(any(Libro.class))).thenReturn(libroEjemplo);

        LibroResponseDTO resultado = libroService.crear(requestDTO);

        assertThat(resultado.getTitulo()).isEqualTo("El Quijote");
        assertThat(resultado.getIsbn()).isEqualTo("978-84-376-0494-7");
        verify(libroRepository).save(any(Libro.class));
    }

    @Test
    @DisplayName("crear: lanza RecursoDuplicadoException cuando el ISBN ya existe")
    void crear_lanzaExcepcionCuandoIsbnDuplicado() {
        when(libroRepository.existsByIsbn(requestDTO.getIsbn())).thenReturn(true);

        assertThatThrownBy(() -> libroService.crear(requestDTO))
                .isInstanceOf(RecursoDuplicadoException.class)
                .hasMessageContaining("ISBN");

        verify(libroRepository, never()).save(any());
    }

    // ── actualizar ────────────────────────────────────────────────────────────

    @Test
    @DisplayName("actualizar: modifica el libro cuando existe")
    void actualizar_modificaLibroExistente() {
        when(libroRepository.findById(1L)).thenReturn(Optional.of(libroEjemplo));
        when(libroRepository.save(any(Libro.class))).thenReturn(libroEjemplo);

        LibroRequestDTO nuevoDTO = new LibroRequestDTO();
        nuevoDTO.setTitulo("El Quijote - Nueva Edición");
        nuevoDTO.setCodigoCatalogo("LIB-001");
        nuevoDTO.setFechaPublicacion(LocalDate.of(1605, 1, 1));
        nuevoDTO.setAutor("Miguel de Cervantes");
        nuevoDTO.setIsbn("978-84-376-0494-7");
        nuevoDTO.setEditorial("Alfaguara");
        nuevoDTO.setNumeroPaginas(900);
        nuevoDTO.setGenero("Clásico");

        LibroResponseDTO resultado = libroService.actualizar(1L, nuevoDTO);

        assertThat(resultado).isNotNull();
        verify(libroRepository).save(any(Libro.class));
    }

    @Test
    @DisplayName("actualizar: lanza RecursoNoEncontradoException cuando el libro no existe")
    void actualizar_lanzaExcepcionCuandoNoExiste() {
        when(libroRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> libroService.actualizar(99L, requestDTO))
                .isInstanceOf(RecursoNoEncontradoException.class);
    }

    // ── cambiarEstado ─────────────────────────────────────────────────────────

    @Test
    @DisplayName("cambiarEstado: actualiza el estado del libro correctamente")
    void cambiarEstado_actualizaEstadoCorrectamente() {
        when(libroRepository.findById(1L)).thenReturn(Optional.of(libroEjemplo));
        when(libroRepository.save(any(Libro.class))).thenReturn(libroEjemplo);

        libroService.cambiarEstado(1L, EstadoItem.EN_MANTENIMIENTO);

        verify(libroRepository).save(argThat(libro ->
                EstadoItem.EN_MANTENIMIENTO.equals(libro.getEstado())));
    }

    // ── eliminar ──────────────────────────────────────────────────────────────

    @Test
    @DisplayName("eliminar: elimina el libro cuando existe")
    void eliminar_eliminaLibroExistente() {
        when(libroRepository.existsById(1L)).thenReturn(true);
        doNothing().when(libroRepository).deleteById(1L);

        libroService.eliminar(1L);

        verify(libroRepository).deleteById(1L);
    }

    @Test
    @DisplayName("eliminar: lanza RecursoNoEncontradoException cuando el libro no existe")
    void eliminar_lanzaExcepcionCuandoNoExiste() {
        when(libroRepository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> libroService.eliminar(99L))
                .isInstanceOf(RecursoNoEncontradoException.class);

        verify(libroRepository, never()).deleteById(any());
    }

    // ── Polimorfismo / descripción catálogo ───────────────────────────────────

    @Test
    @DisplayName("descripcionCatalogo: contiene datos del libro (polimorfismo)")
    void descripcionCatalogo_contieneInformacionDelLibro() {
        when(libroRepository.findById(1L)).thenReturn(Optional.of(libroEjemplo));

        LibroResponseDTO resultado = libroService.buscarPorId(1L);

        assertThat(resultado.getDescripcionCatalogo())
                .contains("El Quijote")
                .contains("Miguel de Cervantes")
                .contains("978-84-376-0494-7");
    }
}
