package com.biblioteca.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.*;

/**
 * Pruebas que verifican el correcto funcionamiento del POLIMORFISMO
 * en la jerarquía de ItemBiblioteca.
 *
 * Demuestra que cada subclase implementa los métodos abstractos de forma diferente.
 */
@DisplayName("Polimorfismo - Jerarquía ItemBiblioteca")
class ItemBibliotecaPolimorfismoTest {

    @Test
    @DisplayName("Libro: getDiasMaximoPrestamo retorna 15")
    void libro_diasMaximoPrestamo_es15() {
        Libro libro = new Libro("Test", "L-01", LocalDate.now(),
                "Autor", "000-0000000001", "Editorial", 100, "Test");

        assertThat(libro.getDiasMaximoPrestamo()).isEqualTo(15);
    }

    @Test
    @DisplayName("Revista: getDiasMaximoPrestamo retorna 7")
    void revista_diasMaximoPrestamo_es7() {
        Revista revista = new Revista("Test", "R-01", LocalDate.now(),
                "Editorial", 1, "0000-0001", "Tecnología");

        assertThat(revista.getDiasMaximoPrestamo()).isEqualTo(7);
    }

    @Test
    @DisplayName("Dvd: getDiasMaximoPrestamo retorna 3")
    void dvd_diasMaximoPrestamo_es3() {
        Dvd dvd = new Dvd("Test", "D-01", LocalDate.now(),
                "Director", 90, "Acción", "Todo público", "Español");

        assertThat(dvd.getDiasMaximoPrestamo()).isEqualTo(3);
    }

    @Test
    @DisplayName("obtenerCategoria: cada subclase retorna su nombre correcto")
    void obtenerCategoria_cadaSubclaseRetornaCategoriaPorpia() {
        ItemBiblioteca libro = new Libro("T", "L-02", LocalDate.now(),
                "A", "000-0000000002", "E", 10, "G");
        ItemBiblioteca revista = new Revista("T", "R-02", LocalDate.now(),
                "E", 1, "0000-0002", "T");
        ItemBiblioteca dvd = new Dvd("T", "D-02", LocalDate.now(),
                "D", 60, "G", "C", "I");

        assertThat(libro.obtenerCategoria()).isEqualTo("Libro");
        assertThat(revista.obtenerCategoria()).isEqualTo("Revista");
        assertThat(dvd.obtenerCategoria()).isEqualTo("DVD");
    }

    @Test
    @DisplayName("estaDisponible: nuevo ítem está disponible por defecto")
    void estaDisponible_nuevoItemEstaDisponiblePorDefecto() {
        Libro libro = new Libro("T", "L-03", LocalDate.now(),
                "A", "000-0000000003", "E", 10, "G");

        assertThat(libro.estaDisponible()).isTrue();
        assertThat(libro.getEstado()).isEqualTo(EstadoItem.DISPONIBLE);
    }

    @Test
    @DisplayName("estaDisponible: ítem prestado no está disponible")
    void estaDisponible_itemPrestadoNoEstaDisponible() {
        Libro libro = new Libro("T", "L-04", LocalDate.now(),
                "A", "000-0000000004", "E", 10, "G");
        libro.setEstado(EstadoItem.PRESTADO);

        assertThat(libro.estaDisponible()).isFalse();
    }

    @Test
    @DisplayName("obtenerDescripcionCatalogo: Libro incluye autor e ISBN")
    void descripcionCatalogo_libroContieneAutorEIsbn() {
        Libro libro = new Libro("Clean Code", "L-05", LocalDate.of(2008, 1, 1),
                "Robert Martin", "978-0-13-235088-4", "Prentice Hall", 464, "Programación");

        String descripcion = libro.obtenerDescripcionCatalogo();

        assertThat(descripcion)
                .contains("Robert Martin")
                .contains("978-0-13-235088-4")
                .contains("Clean Code");
    }

    @Test
    @DisplayName("obtenerDescripcionCatalogo: Revista incluye ISSN y edición")
    void descripcionCatalogo_revistaContieneIssnYEdicion() {
        Revista revista = new Revista("IEEE Spectrum", "R-05", LocalDate.now(),
                "IEEE", 42, "0018-9235", "Tecnología");

        String descripcion = revista.obtenerDescripcionCatalogo();

        assertThat(descripcion)
                .contains("0018-9235")
                .contains("42")
                .contains("IEEE Spectrum");
    }

    @Test
    @DisplayName("obtenerDescripcionCatalogo: DVD incluye director")
    void descripcionCatalogo_dvdContieneDirector() {
        Dvd dvd = new Dvd("Inception", "D-05", LocalDate.of(2010, 7, 16),
                "Christopher Nolan", 148, "Ciencia Ficción", "Mayores de 13", "Inglés");

        String descripcion = dvd.obtenerDescripcionCatalogo();

        assertThat(descripcion)
                .contains("Christopher Nolan")
                .contains("Inception");
    }

    @Test
    @DisplayName("Polimorfismo: tratamiento uniforme a través de la superclase")
    void polimorfismo_tratamientoUniformeComoItemBiblioteca() {
        ItemBiblioteca[] items = {
                new Libro("Libro", "L-06", LocalDate.now(), "A", "000-0000000006", "E", 10, "G"),
                new Revista("Revista", "R-06", LocalDate.now(), "E", 1, "0000-0006", "T"),
                new Dvd("DVD", "D-06", LocalDate.now(), "D", 60, "G", "C", "I")
        };

        // Todos deben responder al mismo mensaje desde la referencia de la superclase
        for (ItemBiblioteca item : items) {
            assertThat(item.estaDisponible()).isTrue();
            assertThat(item.obtenerDescripcionCatalogo()).isNotBlank();
            assertThat(item.obtenerCategoria()).isNotBlank();
            assertThat(item.getDiasMaximoPrestamo()).isPositive();
        }
    }
}
