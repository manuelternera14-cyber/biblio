package com.biblioteca.dto;

import com.biblioteca.model.Usuario;

/**
 * DTO de respuesta para un Usuario.
 */
public class UsuarioResponseDTO {

    private Long id;
    private String nombre;
    private String apellido;
    private String nombreCompleto;
    private String email;
    private String numeroDocumento;
    private String telefono;
    private boolean activo;

    public static UsuarioResponseDTO from(Usuario usuario) {
        UsuarioResponseDTO dto = new UsuarioResponseDTO();
        dto.id = usuario.getId();
        dto.nombre = usuario.getNombre();
        dto.apellido = usuario.getApellido();
        dto.nombreCompleto = usuario.getNombreCompleto();
        dto.email = usuario.getEmail();
        dto.numeroDocumento = usuario.getNumeroDocumento();
        dto.telefono = usuario.getTelefono();
        dto.activo = usuario.isActivo();
        return dto;
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getNombreCompleto() { return nombreCompleto; }
    public String getEmail() { return email; }
    public String getNumeroDocumento() { return numeroDocumento; }
    public String getTelefono() { return telefono; }
    public boolean isActivo() { return activo; }
}
