package com.umarestaurante.backend.models;

import jakarta.persistence.*;

@Entity
@Table(name = "producto_alergenos")
public class alergenos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long productoId;

    @Column(nullable = false, length = 100)
    private String nombreAlergeno;

    @Column(nullable = false, length = 30)
    private String nivelRiesgo;

    @Column(length = 250)
    private String notas;

    public alergenos() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getProductoId() { return productoId; }
    public void setProductoId(Long productoId) { this.productoId = productoId; }

    public String getNombreAlergeno() { return nombreAlergeno; }
    public void setNombreAlergeno(String nombreAlergeno) { this.nombreAlergeno = nombreAlergeno; }

    public String getNivelRiesgo() { return nivelRiesgo; }
    public void setNivelRiesgo(String nivelRiesgo) { this.nivelRiesgo = nivelRiesgo; }

    public String getNotas() { return notas; }
    public void setNotas(String notas) { this.notas = notas; }
}