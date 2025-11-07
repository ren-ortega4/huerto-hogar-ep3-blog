package com.huertohogar.blog.DTO;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BlogDTO {
    private Long id;
    private String titulo;
    private String tipo;
    private Date fecha;
    private String resumen;
    private Boolean destacado;
    private Boolean urgente;
    private Boolean activo;
    private Date fechaPublicacion;
    private TiendaDTO tienda; // Información completa de la tienda obtenida vía Feign
}
