package com.umarestaurante.backend.model;

import jakarta.persistence.*;
import lombok.*;

/**
 * Mesa física dentro de una sucursal.
 * Tabla: mesas
 */
@Entity
@Table(name = "mesas",
        uniqueConstraints = @UniqueConstraint(columnNames = {"id_sucursal", "numero"}))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Mesa {

    public enum EstadoMesa { DISPONIBLE, OCUPADA, RESERVADA, FUERA_DE_SERVICIO }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_mesa")
    private Long id;

    @Column(nullable = false)
    private Integer numero;

    @Column(nullable = false)
    private Integer capacidad;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoMesa estado = EstadoMesa.DISPONIBLE;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_sucursal", nullable = false)
    private Sucursal sucursal;
}
