package com.parqueaderoAutoSlot.AutoSlot.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * Entidad que gestiona las sesiones activas de usuarios.
 * Controla tokens, dispositivos conectados y expiración.
 * Esencial para los módulos web y móvil de AutoSlot.
 */
@Entity
@Table(name = "sesion_usuario")
@Data
public class SesionUsuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_sesion")
    private Long idSesion;

    // Relación con Usuario: una sesión pertenece a un usuario
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    // Token JWT único por sesión
    @Column(name = "token", nullable = false, unique = true, length = 512)
    private String token;

    // Módulo desde donde se conectó el usuario
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_dispositivo", nullable = false)
    private TipoDispositivo tipoDispositivo;

    // IP del dispositivo conectado
    @Column(name = "ip_address", length = 45)
    private String ipAddress;

    @Column(name = "dispositivo", length = 100)
    private String dispositivo;

    @Column(name = "fecha_inicio", nullable = false)
    private LocalDateTime fechaInicio = LocalDateTime.now();

    // Fecha en que el token expira automáticamente
    @Column(name = "fecha_expiracion", nullable = false)
    private LocalDateTime fechaExpiracion;

    // Se llena cuando el usuario cierra sesión manualmente
    @Column(name = "fecha_cierre")
    private LocalDateTime fechaCierre;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado")
    private EstadoSesion estado = EstadoSesion.activa;

    public enum TipoDispositivo { web, movil, stand_alone }
    public enum EstadoSesion   { activa, expirada, cerrada }
}