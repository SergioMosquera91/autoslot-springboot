package com.parqueaderoAutoSlot.AutoSlot.model;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entidad que registra snapshots de ocupación por hora.
 * Permite análisis de tendencias y reportes avanzados de AutoSlot.
 */
@Entity
@Table(name = "ocupacion_historica")
@Data
public class OcupacionHistorica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ocupacion")
    private Long idOcupacion;

    // Parqueadero al que corresponde el registro
    @Column(name = "id_parqueadero", nullable = false)
    private Long idParqueadero;

    // Fecha y hora exacta del snapshot de ocupación
    @Column(name = "fecha_hora", nullable = false)
    private LocalDateTime fechaHora;

    @Column(name = "puestos_carros_ocupados")
    private Integer puestosCarrosOcupados = 0;

    @Column(name = "puestos_motos_ocupados")
    private Integer puestosMotoasOcupados = 0;

    // Porcentaje total de ocupación (0.00 a 100.00)
    @Column(name = "porcentaje_ocupacion", precision = 5, scale = 2)
    private BigDecimal porcentajeOcupacion;

    // Ingresos generados durante esa hora
    @Column(name = "ingresos_hora", precision = 10, scale = 2)
    private BigDecimal ingresosHora = BigDecimal.ZERO;
}