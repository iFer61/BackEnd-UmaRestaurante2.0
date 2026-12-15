package com.umarestaurante.backend.models;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "liquidaciones_cierre")
public class cierre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate fechaCierre;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal totalVentasBrutas = BigDecimal.ZERO;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal totalDescuentosCeroDesperdicio = BigDecimal.ZERO;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal totalNetoLiquidado = BigDecimal.ZERO;

    @Column(nullable = false, length = 30)
    private String estado;

    public cierre() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getFechaCierre() { return fechaCierre; }
    public void setFechaCierre(LocalDate fechaCierre) { this.fechaCierre = fechaCierre; }

    public BigDecimal getTotalVentasBrutas() { return totalVentasBrutas; }
    public void setTotalVentasBrutas(BigDecimal totalVentasBrutas) { this.totalVentasBrutas = totalVentasBrutas; }

    public BigDecimal getTotalDescuentosCeroDesperdicio() { return totalDescuentosCeroDesperdicio; }
    public void setTotalDescuentosCeroDesperdicio(BigDecimal totalDescuentosCeroDesperdicio) {
        this.totalDescuentosCeroDesperdicio = totalDescuentosCeroDesperdicio;
    }

    public BigDecimal getTotalNetoLiquidado() { return totalNetoLiquidado; }
    public void setTotalNetoLiquidado(BigDecimal totalNetoLiquidado) { this.totalNetoLiquidado = totalNetoLiquidado; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}