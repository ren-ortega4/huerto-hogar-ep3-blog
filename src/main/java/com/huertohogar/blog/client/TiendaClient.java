package com.huertohogar.blog.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.huertohogar.blog.DTO.TiendaDTO;

@FeignClient(name = "tienda", url = "http://localhost:8091")
public interface TiendaClient {

    @GetMapping("/api/v1/tienda")
    List<TiendaDTO> obtenerTiendas();
    
    @GetMapping("/api/v1/tienda/{id}")
    TiendaDTO obtenerTiendaPorId(@PathVariable("id") Long id);
}
