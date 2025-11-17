package com.animalia.tarea4.model;

import jakarta.persistence.*;

@Entity
@Table(name = "foto")
public class Foto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 300)
    private String ruta_archivo;

    @Column(nullable = false, length = 300)
    private String nombre_archivo; 

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "actividad_id", nullable = false) 
    private AvisoAdopcion aviso;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getRuta_archivo() { return ruta_archivo; }
    public void setRuta_archivo(String ruta_archivo) { this.ruta_archivo = ruta_archivo; }
    public String getNombre_archivo() { return nombre_archivo; }
    public void setNombre_archivo(String nombre_archivo) { this.nombre_archivo = nombre_archivo; }
    public AvisoAdopcion getAviso() { return aviso; }
    public void setAviso(AvisoAdopcion aviso) { this.aviso = aviso; }
}