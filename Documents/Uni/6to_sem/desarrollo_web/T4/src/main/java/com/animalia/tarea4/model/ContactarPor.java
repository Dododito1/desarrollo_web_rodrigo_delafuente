package com.animalia.tarea4.model;

import jakarta.persistence.*;

@Entity
@Table(name = "contactar_por")
public class ContactarPor {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoContacto nombre;

    @Column(nullable = false, length = 150)
    private String identificador;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "actividad_id", nullable = false) 
    private AvisoAdopcion aviso;

    
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public TipoContacto getNombre() { return nombre; }
    public void setNombre(TipoContacto nombre) { this.nombre = nombre; }
    public String getIdentificador() { return identificador; }
    public void setIdentificador(String identificador) { this.identificador = identificador; }
    public AvisoAdopcion getAviso() { return aviso; }
    public void setAviso(AvisoAdopcion aviso) { this.aviso = aviso; }

    
    public enum TipoContacto {
        whatsapp, telegram, X, instagram, tiktok, otra
    }
}