package com.huertohogar.blog.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.huertohogar.blog.model.Blog;

@Repository
public interface BlogRepository extends JpaRepository<Blog, Long>{
    
    // Buscar blogs por tienda ID
    List<Blog> findByTiendaId(Long tiendaId);
    
    // Buscar blogs destacados
    List<Blog> findByDestacadoTrue();
    
    // Buscar blogs urgentes
    List<Blog> findByUrgenteTrue();
    
    // Buscar blogs activos
    List<Blog> findByActivoTrue();
    
    // Buscar blogs por tipo
    List<Blog> findByTipo(String tipo);
    
    // Buscar blogs destacados y activos
    List<Blog> findByDestacadoTrueAndActivoTrue();
    
    // Buscar blogs urgentes y activos
    List<Blog> findByUrgenteTrueAndActivoTrue();
}
