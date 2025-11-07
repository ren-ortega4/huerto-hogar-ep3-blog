package com.huertohogar.blog.model;

import java.util.Date;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "blog")
public class Blog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "titulo", nullable = false)
    private String titulo;

    @Column(name = "tipo", nullable = false)
    private String tipo;

    @Column(name = "fecha", nullable = false)
    private Date fecha;

    @Column(name = "resumen", nullable = false)
    private String resumen;

    @Column(name = "destacado", nullable = false)
    private Boolean destacado = false;

    @Column(name = "urgente", nullable = false)
    private Boolean urgente = false;

    @Column(name = "activo")
    private Boolean activo; 

    @Column(name = "fecha_publicacion")
    private Date fechaPublicacion; 

    @Column(name = "tienda_id")
    private Long tiendaId; // Solo almacenas el ID de la tienda

}
