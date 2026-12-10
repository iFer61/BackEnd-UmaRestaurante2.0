package com.umarestaurante.backend.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "cliente_alergias")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClienteAlergia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cliente_alergia")
    private Long idClienteAlergia;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_cliente", nullable = false)
    private Cliente cliente;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_alergia", nullable = false)
    private Alergia alergia;

    @Column(name = "nivel_severidad", nullable = false, length = 30)
    private String nivelSeveridad;

    @Column(name = "observaciones", length = 250)
    private String observaciones;
}