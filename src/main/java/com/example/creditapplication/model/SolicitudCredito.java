package com.example.creditapplication.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name = "solicitudes_credito")
public class SolicitudCredito {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Información Personal
    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
    @Column(name = "nombre_completo")
    private String nombreCompleto;

    @NotBlank(message = "El cargo es obligatorio")
    @Size(max = 50, message = "El cargo no debe exceder 50 caracteres")
    @Column(name = "cargo")
    private String cargo;

    @NotBlank(message = "El nombre del negocio es obligatorio")
    @Size(max = 100, message = "El nombre del negocio no debe exceder 100 caracteres")
    @Column(name = "nombre_negocio")
    private String nombreNegocio;

    @NotBlank(message = "El número de identificación tributaria es obligatorio")
    @Pattern(regexp = "\\d{10,13}", message = "El número de identificación debe tener entre 10 y 13 dígitos")
    @Column(name = "numero_identificacion_tributaria")
    private String numeroIdentificacionTributaria;

    // Información de Contacto
    @NotBlank(message = "La dirección es obligatoria")
    @Size(max = 200, message = "La dirección no debe exceder 200 caracteres")
    @Column(name = "direccion")
    private String direccion;

    @NotBlank(message = "La ciudad es obligatoria")
    @Size(max = 50, message = "La ciudad no debe exceder 50 caracteres")
    @Column(name = "ciudad")
    private String ciudad;

    @NotBlank(message = "El estado es obligatorio")
    @Size(max = 50, message = "El estado no debe exceder 50 caracteres")
    @Column(name = "estado")
    private String estado;

    @NotBlank(message = "El código postal es obligatorio")
    @Pattern(regexp = "\\d{5}", message = "El código postal debe tener 5 dígitos")
    @Column(name = "codigo_postal")
    private String codigoPostal;

    // Información de la Compañía
    @NotBlank(message = "El tipo de negocio es obligatorio")
    @Size(max = 100, message = "El tipo de negocio no debe exceder 100 caracteres")
    @Column(name = "tipo_negocio")
    private String tipoNegocio;

    @Column(name = "inicio_actividad")
    private LocalDate inicioActividad;

    @Column(name = "forma_legal")
    private String formaLegal;

    @Column(name = "telefono")
    private String telefono;

    @Column(name = "fecha_registro")
    private LocalDate fechaRegistro;

    // Constructores
    public SolicitudCredito() {
        this.fechaRegistro = LocalDate.now();
    }

    public SolicitudCredito(String nombreCompleto, String cargo, String nombreNegocio,
                           String numeroIdentificacionTributaria, String direccion, String ciudad,
                           String estado, String codigoPostal, String tipoNegocio) {
        this.nombreCompleto = nombreCompleto;
        this.cargo = cargo;
        this.nombreNegocio = nombreNegocio;
        this.numeroIdentificacionTributaria = numeroIdentificacionTributaria;
        this.direccion = direccion;
        this.ciudad = ciudad;
        this.estado = estado;
        this.codigoPostal = codigoPostal;
        this.tipoNegocio = tipoNegocio;
        this.fechaRegistro = LocalDate.now();
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }

    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }

    public String getNombreNegocio() { return nombreNegocio; }
    public void setNombreNegocio(String nombreNegocio) { this.nombreNegocio = nombreNegocio; }

    public String getNumeroIdentificacionTributaria() { return numeroIdentificacionTributaria; }
    public void setNumeroIdentificacionTributaria(String numeroIdentificacionTributaria) {
        this.numeroIdentificacionTributaria = numeroIdentificacionTributaria;
    }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getCodigoPostal() { return codigoPostal; }
    public void setCodigoPostal(String codigoPostal) { this.codigoPostal = codigoPostal; }

    public String getTipoNegocio() { return tipoNegocio; }
    public void setTipoNegocio(String tipoNegocio) { this.tipoNegocio = tipoNegocio; }

    public LocalDate getInicioActividad() { return inicioActividad; }
    public void setInicioActividad(LocalDate inicioActividad) { this.inicioActividad = inicioActividad; }

    public String getFormaLegal() { return formaLegal; }
    public void setFormaLegal(String formaLegal) { this.formaLegal = formaLegal; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public LocalDate getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDate fechaRegistro) { this.fechaRegistro = fechaRegistro; }
}
