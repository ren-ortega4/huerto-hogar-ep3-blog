package com.huertohogar.blog.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ComunaDTO {
    private Long id;
    private String nombre;
    private RegionDTO region; // Cambiado de Set<RegionDTO> a RegionDTO
}