package com.biblioteca.service;

import com.biblioteca.dto.UsuarioRequestDTO;
import com.biblioteca.dto.UsuarioResponseDTO;
import com.biblioteca.exception.RecursoDuplicadoException;
import com.biblioteca.exception.RecursoNoEncontradoException;
import com.biblioteca.exception.ReglaNegocioException;
import com.biblioteca.model.Usuario;
import com.biblioteca.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio con la lógica de negocio para la entidad Usuario.
 */
@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    // ── Consultas ─────────────────────────────────────────────────────────────

    @Transactional(readOnly = true)
    public List<UsuarioResponseDTO> listarTodos() {
        return usuarioRepository.findAll()
                .stream()
                .map(UsuarioResponseDTO::from)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<UsuarioResponseDTO> listarActivos() {
        return usuarioRepository.findByActivoTrue()
                .stream()
                .map(UsuarioResponseDTO::from)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public UsuarioResponseDTO buscarPorId(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario", id));
        return UsuarioResponseDTO.from(usuario);
    }

    @Transactional(readOnly = true)
    public UsuarioResponseDTO buscarPorEmail(String email) {
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario", "email: " + email));
        return UsuarioResponseDTO.from(usuario);
    }

    @Transactional(readOnly = true)
    public List<UsuarioResponseDTO> buscarPorNombre(String nombre) {
        return usuarioRepository
                .findByNombreContainingIgnoreCaseOrApellidoContainingIgnoreCase(nombre, nombre)
                .stream()
                .map(UsuarioResponseDTO::from)
                .collect(Collectors.toList());
    }

    // ── Escritura ─────────────────────────────────────────────────────────────

    @Transactional
    public UsuarioResponseDTO crear(UsuarioRequestDTO dto) {
        if (usuarioRepository.existsByEmail(dto.getEmail())) {
            throw new RecursoDuplicadoException("email", dto.getEmail());
        }
        if (usuarioRepository.existsByNumeroDocumento(dto.getNumeroDocumento())) {
            throw new RecursoDuplicadoException("número de documento", dto.getNumeroDocumento());
        }

        Usuario usuario = new Usuario(
                dto.getNombre(),
                dto.getApellido(),
                dto.getEmail(),
                dto.getNumeroDocumento(),
                dto.getTelefono()
        );
        return UsuarioResponseDTO.from(usuarioRepository.save(usuario));
    }

    @Transactional
    public UsuarioResponseDTO actualizar(Long id, UsuarioRequestDTO dto) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario", id));

        // Verificar unicidad solo si cambió el valor
        if (!usuario.getEmail().equals(dto.getEmail())
                && usuarioRepository.existsByEmail(dto.getEmail())) {
            throw new RecursoDuplicadoException("email", dto.getEmail());
        }
        if (!usuario.getNumeroDocumento().equals(dto.getNumeroDocumento())
                && usuarioRepository.existsByNumeroDocumento(dto.getNumeroDocumento())) {
            throw new RecursoDuplicadoException("número de documento", dto.getNumeroDocumento());
        }

        usuario.setNombre(dto.getNombre());
        usuario.setApellido(dto.getApellido());
        usuario.setEmail(dto.getEmail());
        usuario.setNumeroDocumento(dto.getNumeroDocumento());
        usuario.setTelefono(dto.getTelefono());

        return UsuarioResponseDTO.from(usuarioRepository.save(usuario));
    }

    /**
     * Desactiva un usuario (baja lógica). No permite desactivar si tiene préstamos activos.
     */
    @Transactional
    public UsuarioResponseDTO desactivar(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario", id));

        boolean tienePrestamosActivos = usuario.getPrestamos().stream()
                .anyMatch(p -> com.biblioteca.model.EstadoPrestamo.ACTIVO.equals(p.getEstado()));

        if (tienePrestamosActivos) {
            throw new ReglaNegocioException(
                    "No se puede desactivar al usuario '" + usuario.getNombreCompleto()
                    + "' porque tiene préstamos activos pendientes de devolución.");
        }

        usuario.setActivo(false);
        return UsuarioResponseDTO.from(usuarioRepository.save(usuario));
    }

    @Transactional
    public UsuarioResponseDTO activar(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario", id));
        usuario.setActivo(true);
        return UsuarioResponseDTO.from(usuarioRepository.save(usuario));
    }

    @Transactional
    public void eliminar(Long id) {
        if (!usuarioRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("Usuario", id);
        }
        usuarioRepository.deleteById(id);
    }
}
