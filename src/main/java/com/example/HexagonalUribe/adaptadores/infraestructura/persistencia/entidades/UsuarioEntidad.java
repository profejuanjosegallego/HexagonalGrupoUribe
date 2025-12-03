package com.example.HexagonalUribe.adaptadores.infraestructura.persistencia.entidades;
import com.example.HexagonalUribe.aplicacion.dominio.enums.EstadoUsuario;
import com.example.HexagonalUribe.aplicacion.dominio.enums.TipoDocumento;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class UsuarioEntidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name="names", nullable = false, length = 50)
    private String nombres;

    @Column(name="email", nullable = false, unique = true, length = 50)
    private String correo;

    @Column(name="password", nullable = false, length = 10)
    private String contraseña;

    @Enumerated(EnumType.STRING)
    @Column(name="status", nullable = false)
    private EstadoUsuario estado;

    @Column(name="dateOfBirth")
    private LocalDate fechaNacimiento;

    @Enumerated(EnumType.STRING)
    @Column(name="idType", nullable = false)
    private TipoDocumento tipoDocumento;

    @Column(name="document", nullable = false, unique = true, length = 12)
    private String documento;

    // Relación con Empleado si la necesitas:
    // @OneToOne(mappedBy = "usuario")
    // private EmpleadoEntity empleado;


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
