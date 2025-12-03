package com.example.HexagonalUribe.adaptadores.infraestructura.web.dto;

import com.example.HexagonalUribe.aplicacion.dominio.enums.EstadoUsuario;

import java.time.LocalDate;

public class UsuarioRespuestaDTO {

    private Integer id;
    private String nombres;
    private String correo;
    private EstadoUsuario estado;
    private LocalDate fechaNacimiento;
    private String documento;

    public UsuarioRespuestaDTO() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public EstadoUsuario getEstado() {
        return estado;
    }

    public void setEstado(EstadoUsuario estado) {
        this.estado = estado;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }
}
