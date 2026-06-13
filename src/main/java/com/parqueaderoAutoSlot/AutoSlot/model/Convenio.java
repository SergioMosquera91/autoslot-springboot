package com.parqueaderoAutoSlot.AutoSlot.model;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Entidad que representa convenios corporativos con empresas aliadas.
 * Permite tarifas especiales para empleados de empresas con convenio.
 */
@Entity
@Table(name = "convenio")
@Data
public class Convenio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_convenio")
    private Long idConvenio;

    @Column(name = "nombre_empresa", nullable = false, length = 150)
    private String nombreEmpresa;

    @Column(name = "nit_empresa", nullable = false, unique = true, length = 30)
    private String nitEmpresa;

    @Column(name = "contacto", length = 100)
    private String contacto;

    @Column(name = "telefono", length = 20)
    private String telefono;

    @Column(name = "correo", length = 100)
    private String correo;

    // Porcentaje de descuento para empleados del convenio
    @Column(name = "descuento_pct", precision = 5, scale = 2)
    private BigDecimal descuentoPct = BigDecimal.ZERO;

    // Null = sin límite de vehículos simultáneos
    @Column(name = "cupo_maximo")
    private Integer cupoMaximo;

    @Column(name = "fecha_inicio", nullable = false)
    private LocalDate fechaInicio;

    @Column(name = "fecha_fin")
    private LocalDate fechaFin;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado")
    private EstadoConvenio estado = EstadoConvenio.activo;

    public enum EstadoConvenio { activo, inactivo }
}