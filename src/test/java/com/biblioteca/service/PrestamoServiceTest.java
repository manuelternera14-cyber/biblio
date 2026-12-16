package com.biblioteca.service;

import com.biblioteca.dto.PrestamoRequestDTO;
import com.biblioteca.dto.PrestamoResponseDTO;
import com.biblioteca.exception.RecursoNoEncontradoException;
import com.biblioteca.exception.ReglaNegocioException;
import com.biblioteca.model.*;
import com.biblioteca.repository.ItemBibliotecaRepository;
import com.biblioteca.repository.PrestamoRepository;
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
 * Pruebas unitarias para PrestamoService.
 * Verifica las reglas de negocio críticas del sistema.
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("PrestamoService - Pruebas Unitarias")
class PrestamoServiceTest {

    @Mock
    private PrestamoRepository prestamoRepository;

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private ItemBibliotecaRepository itemRepository;

    @InjectMocks
    private PrestamoService prestamoService;

    private Usuario usuarioActivo;
    private Usuario usuarioInactivo;
    private Libro libroDisponible;
    private Libro libroPrestado;
    private Prestamo prestamoActivo;
    private PrestamoRequestDTO requestDTO;

    @BeforeEach
    void setUp() {
        usuarioActivo = new Usuario("Ana", "García", "ana@test.com", "12345678", "3001234567");

        usuarioInactivo = new Usuario("Luis", "Pérez", "luis@test.com", "87654321", "3007654321");
        usuarioInactivo.setActivo(false);

        libroDisponible = new Libro("Clean Code", "LIB-002", LocalDate.of(2008, 8, 1),
                "Robert Martin", "978-0-13-235088-4", "Prentice Hall", 464, "Programación");

        libroPrestado = new Libro("Refactoring", "LIB-003", LocalDate.of(1999, 7, 8),
                "Martin Fowler", "978-0-20-148567-7", "Addison-Wesley", 448, "Programación");
        libroPrestado.setEstado(EstadoItem.PRESTADO);

        prestamoActivo = new Prestamo(usuarioActivo, libroDisponible);

        requestDTO = new PrestamoRequestDTO();
        requestDTO.setUsuarioId(1L);
        requestDTO.setItemId(1L);
    }

    // ── crear: casos exitosos ─────────────────────────────────────────────────

    @Test
    @DisplayName("crear: registra préstamo correctamente cuando todo es válido")
    void crear_registraPrestamoCorrectamente() {
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuarioActivo));
        when(itemRepository.findById(1L)).thenReturn(Optional.of(libroDisponible));
        when(prestamoRepository.existsByItemIdAndEstado(1L, EstadoPrestamo.ACTIVO)).thenReturn(false);
        when(itemRepository.save(any())).thenReturn(libroDisponible);
        when(prestamoRepository.save(any(Prestamo.class))).thenReturn(prestamoActivo);

        PrestamoResponseDTO resultado = prestamoService.crear(requestDTO);

        assertThat(resultado).isNotNull();
        verify(prestamoRepository).save(any(Prestamo.class));
        // El ítem debe haber sido marcado como PRESTADO
        verify(itemRepository).save(argThat(item ->
                EstadoItem.PRESTADO.equals(item.getEstado())));
    }

    @Test
    @DisplayName("crear: la fecha de devolución esperada se calcula según tipo de ítem")
    void crear_calculaFechaDevolucionSegunTipoItem() {
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuarioActivo));
        when(itemRepository.findById(1L)).thenReturn(Optional.of(libroDisponible));
        when(prestamoRepository.existsByItemIdAndEstado(1L, EstadoPrestamo.ACTIVO)).thenReturn(false);
        when(itemRepository.save(any())).thenReturn(libroDisponible);
        when(prestamoRepository.save(any(Prestamo.class))).thenAnswer(inv -> inv.getArgument(0));

        prestamoService.crear(requestDTO);

        // Verificar que se guarda un préstamo con fecha de devolución = hoy + 15 días (Libro)
        verify(prestamoRepository).save(argThat(p ->
                p.getFechaDevolucionEsperada().equals(LocalDate.now().plusDays(15))));
    }

    // ── crear: reglas de negocio – casos de error ─────────────────────────────

    @Test
    @DisplayName("crear: lanza ReglaNegocioException cuando el usuario está inactivo")
    void crear_lanzaExcepcionCuandoUsuarioInactivo() {
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuarioInactivo));

        assertThatThrownBy(() -> prestamoService.crear(requestDTO))
                .isInstanceOf(ReglaNegocioException.class)
                .hasMessageContaining("inactivo");

        verify(prestamoRepository, never()).save(any());
    }

    @Test
    @DisplayName("crear: lanza ReglaNegocioException cuando el ítem no está disponible")
    void crear_lanzaExcepcionCuandoItemNoDIsponible() {
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuarioActivo));
        when(itemRepository.findById(1L)).thenReturn(Optional.of(libroPrestado));

        assertThatThrownBy(() -> prestamoService.crear(requestDTO))
                .isInstanceOf(ReglaNegocioException.class)
                .hasMessageContaining("PRESTADO");

        verify(prestamoRepository, never()).save(any());
    }

    @Test
    @DisplayName("crear: lanza ReglaNegocioException cuando ya existe un préstamo activo para el ítem")
    void crear_lanzaExcepcionCuandoYaExistePrestamoActivo() {
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuarioActivo));
        when(itemRepository.findById(1L)).thenReturn(Optional.of(libroDisponible));
        when(prestamoRepository.existsByItemIdAndEstado(1L, EstadoPrestamo.ACTIVO)).thenReturn(true);

        assertThatThrownBy(() -> prestamoService.crear(requestDTO))
                .isInstanceOf(ReglaNegocioException.class)
                .hasMessageContaining("activo");

        verify(prestamoRepository, never()).save(any());
    }

    @Test
    @DisplayName("crear: lanza RecursoNoEncontradoException cuando el usuario no existe")
    void crear_lanzaExcepcionCuandoUsuarioNoExiste() {
        when(usuarioRepository.findById(99L)).thenReturn(Optional.empty());
        requestDTO.setUsuarioId(99L);

        assertThatThrownBy(() -> prestamoService.crear(requestDTO))
                .isInstanceOf(RecursoNoEncontradoException.class)
                .hasMessageContaining("Usuario");
    }

    @Test
    @DisplayName("crear: lanza RecursoNoEncontradoException cuando el ítem no existe")
    void crear_lanzaExcepcionCuandoItemNoExiste() {
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuarioActivo));
        when(itemRepository.findById(99L)).thenReturn(Optional.empty());
        requestDTO.setItemId(99L);

        assertThatThrownBy(() -> prestamoService.crear(requestDTO))
                .isInstanceOf(RecursoNoEncontradoException.class)
                .hasMessageContaining("Ítem");
    }

    // ── registrarDevolucion ───────────────────────────────────────────────────

    @Test
    @DisplayName("registrarDevolucion: procesa la devolución correctamente")
    void registrarDevolucion_procesaDevolucionCorrectamente() {
        when(prestamoRepository.findById(1L)).thenReturn(Optional.of(prestamoActivo));
        when(itemRepository.save(any())).thenReturn(libroDisponible);
        when(prestamoRepository.save(any(Prestamo.class))).thenReturn(prestamoActivo);

        prestamoService.registrarDevolucion(1L);

        // El ítem debe volver a DISPONIBLE
        verify(itemRepository).save(argThat(item ->
                EstadoItem.DISPONIBLE.equals(item.getEstado())));
        // El préstamo debe marcarse como DEVUELTO
        verify(prestamoRepository).save(argThat(p ->
                EstadoPrestamo.DEVUELTO.equals(p.getEstado())));
    }

    @Test
    @DisplayName("registrarDevolucion: lanza ReglaNegocioException si el préstamo ya fue devuelto")
    void registrarDevolucion_lanzaExcepcionSiYaFueDevuelto() {
        prestamoActivo.registrarDevolucion(); // lo marcamos como DEVUELTO
        when(prestamoRepository.findById(1L)).thenReturn(Optional.of(prestamoActivo));

        assertThatThrownBy(() -> prestamoService.registrarDevolucion(1L))
                .isInstanceOf(ReglaNegocioException.class)
                .hasMessageContaining("DEVUELTO");
    }

    // ── listarVencidos ────────────────────────────────────────────────────────

    @Test
    @DisplayName("listarVencidos: retorna lista de préstamos vencidos")
    void listarVencidos_retornaListaVencidos() {
        when(prestamoRepository.findPrestamosVencidos(any(LocalDate.class)))
                .thenReturn(List.of(prestamoActivo));

        List<PrestamoResponseDTO> resultado = prestamoService.listarVencidos();

        assertThat(resultado).hasSize(1);
    }

    // ── eliminar ──────────────────────────────────────────────────────────────

    @Test
    @DisplayName("eliminar: lanza ReglaNegocioException al intentar eliminar un préstamo activo")
    void eliminar_lanzaExcepcionAlEliminarPrestamoActivo() {
        when(prestamoRepository.findById(1L)).thenReturn(Optional.of(prestamoActivo));

        assertThatThrownBy(() -> prestamoService.eliminar(1L))
                .isInstanceOf(ReglaNegocioException.class)
                .hasMessageContaining("activo");

        verify(prestamoRepository, never()).deleteById(any());
    }

    @Test
    @DisplayName("eliminar: elimina el préstamo cuando no está activo")
    void eliminar_eliminaPrestamoDevuelto() {
        prestamoActivo.registrarDevolucion();
        when(prestamoRepository.findById(1L)).thenReturn(Optional.of(prestamoActivo));
        doNothing().when(prestamoRepository).deleteById(1L);

        prestamoService.eliminar(1L);

        verify(prestamoRepository).deleteById(1L);
    }
}
