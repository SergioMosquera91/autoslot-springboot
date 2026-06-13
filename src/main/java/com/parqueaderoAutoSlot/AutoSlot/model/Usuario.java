package com.parqueaderoAutoSlot.AutoSlot.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * Entidad que representa a los usuarios del sistema AutoSlot.
 * Gestiona clientes, empleados y administradores del parqueadero.
 */
@Entity
@Table(name = "usuario")
@Data
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Long idUsuario;

    @Column(name = "nombre_usuario", nullable = false, unique = true, length = 50)
    private String nombreUsuario;

    @Column(name = "contrasena", nullable = false, length = 255)
    private String contrasena;

    @Column(name = "nombre_completo", nullable = false, length = 150)
    private String nombreCompleto;

    @Column(name = "correo", nullable = false, unique = true, length = 100)
    private String correo;

    @Column(name = "telefono", length = 20)
    private String telefono;

    @Column(name = "cedula_nit", unique = true, length = 30)
    private String cedulaNit;

    // Foto de perfil para la app móvil
    @Column(name = "foto_perfil", length = 255)
    private String fotoPerfil;

    // Control de notificaciones push/email
    @Column(name = "acepta_notificaciones")
    private Boolean aceptaNotificaciones = true;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado")
    private EstadoUsuario estado = EstadoUsuario.activo;

    @Column(name = "fecha_registro")
    private LocalDateTime fechaRegistro = LocalDateTime.now();

    @Column(name = "ultima_conexion")
    private LocalDateTime ultimaConexion;

    public enum EstadoUsuario { activo, bloqueado, inactivo }
}