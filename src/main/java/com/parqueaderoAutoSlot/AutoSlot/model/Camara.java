package com.parqueaderoAutoSlot.AutoSlot.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

/**
 * Entidad que modela las cámaras de vigilancia del parqueadero.
 * Da soporte a las fotos de entrada/salida en RegistroMovimiento.
 */
@Entity
@Table(name = "camara")
@Data
public class Camara {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_camara")
    private Long idCamara;

    // Parqueadero donde está instalada la cámara
    @Column(name = "id_parqueadero", nullable = false)
    private Long idParqueadero;

    // Puesto específico que vigila (null = zona general)
    @Column(name = "id_puesto")
    private Long idPuesto;

    @Column(name = "nombre", nullable = false, length = 80)
    private String nombre;

    // IP de la cámara en la red local del parqueadero
    @Column(name = "ip_camara", length = 45)
    private String ipCamara;

    @Column(name = "marca", length = 50)
    private String marca;

    @Column(name = "modelo", length = 50)
    private String modelo;

    // Descripción física de ubicación (ej: "Entrada principal norte")
    @Column(name = "ubicacion", length = 150)
    private String ubicacion;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo", nullable = false)
    private TipoCamara tipo;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado")
    private EstadoCamara estado = EstadoCamara.activa;

    @Column(name = "fecha_instalacion")
    private LocalDate fechaInstalacion;

    // Fecha de la última revisión técnica
    @Column(name = "ultima_revision")
    private LocalDate ultimaRevision;

    public enum TipoCamara  { entrada, salida, zona_general }
    public enum EstadoCamara { activa, inactiva, en_mantenimiento }
}