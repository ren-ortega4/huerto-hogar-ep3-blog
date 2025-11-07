package com.huertohogar.blog.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.huertohogar.blog.DTO.CuponDTO;
import com.huertohogar.blog.model.Cupon;
import com.huertohogar.blog.service.CuponService;

@RestController
@RequestMapping("/api/v1/cupon")
public class CuponController {
    
    @Autowired
    private CuponService cuponService;
    
    // Obtener todos los cupones (solo entidades)
    @GetMapping
    public ResponseEntity<List<Cupon>> obtenerTodosLosCupones() {
        try {
            List<Cupon> cupones = cuponService.obtenerCupones();
            return ResponseEntity.ok(cupones);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // Obtener todos los cupones con información del blog
    @GetMapping("/con-blog")
    public ResponseEntity<List<CuponDTO>> obtenerCuponesConBlog() {
        try {
            List<CuponDTO> cupones = cuponService.obtenerCuponesConBlog();
            return ResponseEntity.ok(cupones);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // Obtener cupones por blog ID
    @GetMapping("/blog/{blogId}")
    public ResponseEntity<List<Cupon>> obtenerCuponesPorBlog(@PathVariable Long blogId) {
        try {
            List<Cupon> cupones = cuponService.obtenerCuponesPorBlog(blogId);
            return ResponseEntity.ok(cupones);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // Crear un nuevo cupón (con relación a blog)
    @PostMapping
    public ResponseEntity<CuponDTO> crearCupon(@RequestBody CuponDTO cuponDTO) {
        try {
            CuponDTO cuponCreado = cuponService.guardarCuponConBlog(cuponDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(cuponCreado);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // Actualizar un cupón existente
    @PutMapping("/{id}")
    public ResponseEntity<CuponDTO> actualizarCupon(@PathVariable Long id, @RequestBody CuponDTO cuponDTO) {
        try {
            cuponDTO.setId(id); // Asegurar que el ID esté correcto
            CuponDTO cuponActualizado = cuponService.guardarCuponConBlog(cuponDTO);
            return ResponseEntity.ok(cuponActualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // Eliminar un cupón
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCupon(@PathVariable Long id) {
        try {
            cuponService.eliminarCupon(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
