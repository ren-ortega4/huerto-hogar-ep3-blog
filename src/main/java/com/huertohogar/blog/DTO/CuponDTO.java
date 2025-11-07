package com.huertohogar.blog.DTO;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CuponDTO {
    private Long id;
    private String codigo;
    private String nombre;
    private Date fechaCreacion;
    private Date fechaExpiracion;
    private Boolean destacado;
    private Double porcentajeDescuento;
    private Boolean activo;
    private Long blogId; // ID del blog asociado
    private BlogDTO blog; // Información completa del blog
}
