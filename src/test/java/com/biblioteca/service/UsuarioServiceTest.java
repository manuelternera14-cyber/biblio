package com.biblioteca.service;

import com.biblioteca.dto.UsuarioRequestDTO;
import com.biblioteca.dto.UsuarioResponseDTO;
import com.biblioteca.exception.RecursoDuplicadoException;
import com.biblioteca.exception.RecursoNoEncontradoException;
import com.biblioteca.exception.ReglaNegocioException;
import com.biblioteca.model.EstadoPrestamo;
import com.biblioteca.model.Libro;
import com.biblioteca.model.Prestamo;
import com.biblioteca.model.Usuario;
import com.biblioteca.repository.UsuarioRepository;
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
 * Pruebas unitarias para UsuarioService.
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("UsuarioService - Pruebas Unitarias")
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioService usuarioService;

    private Usuario usuario;
    private UsuarioRequestDTO requestDTO;

    @BeforeEach
    void setUp() {
        usuario = new Usuario("Carlos", "López", "carlos@test.com", "11223344", "3101234567");

        requestDTO = new UsuarioRequestDTO();
        requestDTO.setNombre("Carlos");
        requestDTO.setApellido("López");
        requestDTO.setEmail("carlos@test.com");
        requestDTO.setNumeroDocumento("11223344");
        requestDTO.setTelefono("3101234567");
    }

    // ── crear ─────────────────────────────────────────────────────────────────

    @Test
    @DisplayName("crear: registra usuario correctamente")
    void crear_registraUsuarioCorrectamente() {
        when(usuarioRepository.existsByEmail(anyString())).thenReturn(false);
        when(usuarioRepository.existsByNumeroDocumento(anyString())).thenReturn(false);
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuario);

        UsuarioResponseDTO resultado = usuarioService.crear(requestDTO);

        assertThat(resultado.getNombre()).isEqualTo("Carlos");
        assertThat(resultado.getNombreCompleto()).isEqualTo("Carlos López");
        assertThat(resultado.isActivo()).isTrue();
    }

    @Test
    @DisplayName("crear: lanza RecursoDuplicadoException cuando el email ya existe")
    void crear_lanzaExcepcionEmailDuplicado() {
        when(usuarioRepository.existsByEmail("carlos@test.com")).thenReturn(true);

        assertThatThrownBy(() -> usuarioService.crear(requestDTO))
                .isInstanceOf(RecursoDuplicadoException.class)
                .hasMessageContaining("email");

        verify(usuarioRepository, never()).save(any());
    }

    @Test
    @DisplayName("crear: lanza RecursoDuplicadoException cuando el documento ya existe")
    void crear_lanzaExcepcionDocumentoDuplicado() {
        when(usuarioRepository.existsByEmail(anyString())).thenReturn(false);
        when(usuarioRepository.existsByNumeroDocumento("11223344")).thenReturn(true);

        assertThatThrownBy(() -> usuarioService.crear(requestDTO))
                .isInstanceOf(RecursoDuplicadoException.class)
                .hasMessageContaining("documento");

        verify(usuarioRepository, never()).save(any());
    }

    // ── buscarPorId ───────────────────────────────────────────────────────────

    @Test
    @DisplayName("buscarPorId: retorna usuario cuando existe")
    void buscarPorId_retornaUsuarioExistente() {
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));

        UsuarioResponseDTO resultado = usuarioService.buscarPorId(1L);

        assertThat(resultado.getEmail()).isEqualTo("carlos@test.com");
    }

    @Test
    @DisplayName("buscarPorId: lanza excepción cuando no existe")
    void buscarPorId_lanzaExcepcionCuandoNoExiste() {
        when(usuarioRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> usuarioService.buscarPorId(99L))
                .isInstanceOf(RecursoNoEncontradoException.class)
                .hasMessageContaining("99");
    }

    // ── desactivar ────────────────────────────────────────────────────────────

    @Test
    @DisplayName("desactivar: desactiva usuario sin préstamos activos")
    void desactivar_desactivaUsuarioSinPrestamosActivos() {
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuario);

        usuarioService.desactivar(1L);

        verify(usuarioRepository).save(argThat(u -> !u.isActivo()));
    }

    @Test
    @DisplayName("desactivar: lanza ReglaNegocioException si tiene préstamos activos")
    void desactivar_lanzaExcepcionConPrestamosActivos() {
        // Simular que el usuario tiene un préstamo activo
        Libro libro = new Libro("Libro Test", "LIB-T1", LocalDate.now(),
                "Autor", "000-0000000000", "Editorial", 100, "Test");
        Prestamo prestamoActivo = new Prestamo(usuario, libro);
        // prestamoActivo ya tiene estado ACTIVO por defecto
        usuario.getPrestamos().add(prestamoActivo);

        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));

        assertThatThrownBy(() -> usuarioService.desactivar(1L))
                .isInstanceOf(ReglaNegocioException.class)
                .hasMessageContaining("préstamos activos");

        verify(usuarioRepository, never()).save(any());
    }

    // ── listarActivos ─────────────────────────────────────────────────────────

    @Test
    @DisplayName("listarActivos: retorna solo usuarios activos")
    void listarActivos_retornaSoloActivos() {
        when(usuarioRepository.findByActivoTrue()).thenReturn(List.of(usuario));

        List<UsuarioResponseDTO> resultado = usuarioService.listarActivos();

        assertThat(resultado).hasSize(1);
        assertThat(resultado.get(0).isActivo()).isTrue();
    }
}
