package com.example.HexagonalUribe.aplicacion.dominio.modelos;

import com.example.HexagonalUribe.aplicacion.dominio.enums.EstadoUsuario;
import com.example.HexagonalUribe.aplicacion.dominio.enums.TipoDocumento;

import java.time.LocalDate;

public class Usuario {
    private Integer id;
    private String nombres;
    private String correo;
    private String contraseña;
    private EstadoUsuario estado;
    private LocalDate fechaNacimiento;
    private TipoDocumento tipoDocumento;
    private String documento;

    public Usuario() {}

    public Usuario(Integer id, String nombres, String correo, String contraseña,
                   EstadoUsuario estado, LocalDate fechaNacimiento,
                   TipoDocumento tipoDocumento, String documento) {
        this.id = id;
        this.nombres = nombres;
        this.correo = correo;
        this.contraseña = contraseña;
        this.estado = estado;
        this.fechaNacimiento = fechaNacimiento;
        this.tipoDocumento = tipoDocumento;
        this.documento = documento;
    }

    // Getters y setters...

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

    public String getContraseña() {
        return contraseña;
    }
    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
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

    public TipoDocumento getTipoDocumento() {
        return tipoDocumento;
    }
    public void setTipoDocumento(TipoDocumento tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getDocumento() {
        return documento;
    }
    public void setDocumento(String documento) {
        this.documento = documento;
    }
}
