package com.huertohogar.blog.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.huertohogar.blog.DTO.BlogDTO;
import com.huertohogar.blog.DTO.TiendaDTO;
import com.huertohogar.blog.client.TiendaClient;
import com.huertohogar.blog.model.Blog;
import com.huertohogar.blog.repository.BlogRepository;

import feign.FeignException;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class BlogService {

    @Autowired
    private BlogRepository blogRepository;
    
    @Autowired
    private TiendaClient tiendaClient;

    // Método básico para obtener todos los blogs
    public List<Blog> obtenerBlogs(){
        return blogRepository.findAll();
    }
    
    // Método para obtener un blog por ID
    public Blog obtenerBlogPorId(Long id){
        return blogRepository.findById(id).orElse(null);
    }
    
    // Método para obtener blogs por tienda ID
    public List<Blog> obtenerBlogsPorTienda(Long tiendaId){
        return blogRepository.findByTiendaId(tiendaId);
    }
    
    // Método para obtener blogs destacados
    public List<Blog> obtenerBlogsDestacados(){
        return blogRepository.findByDestacadoTrue();
    }
    
    // Método para obtener blogs urgentes
    public List<Blog> obtenerBlogsUrgentes(){
        return blogRepository.findByUrgenteTrue();
    }
    
    // Método para obtener blogs activos
    public List<Blog> obtenerBlogsActivos(){
        return blogRepository.findByActivoTrue();
    }
    
    // Método para obtener blogs con información de tienda
    public List<BlogDTO> obtenerBlogsConTienda(){
        List<Blog> blogs = blogRepository.findAll();
        return blogs.stream().map(this::convertirABlogDTO).collect(Collectors.toList());
    }
    
    private BlogDTO convertirABlogDTO(Blog blog) {
        BlogDTO blogDTO = new BlogDTO();
        blogDTO.setId(blog.getId());
        blogDTO.setTitulo(blog.getTitulo());
        blogDTO.setTipo(blog.getTipo());
        blogDTO.setFecha(blog.getFecha());
        blogDTO.setResumen(blog.getResumen());
        blogDTO.setDestacado(blog.getDestacado());
        blogDTO.setUrgente(blog.getUrgente());
        blogDTO.setActivo(blog.getActivo());
        blogDTO.setFechaPublicacion(blog.getFechaPublicacion());
        
        // Obtener información de la tienda vía Feign si tiene tiendaId
        if (blog.getTiendaId() != null) {
            try {
                TiendaDTO tienda = obtenerTiendaPorId(blog.getTiendaId());
                if (tienda != null) {
                    blogDTO.setTienda(tienda);
                }
            } catch (Exception e) {
                // Error al obtener tienda, continuar sin información de tienda
                // Se puede agregar logging aquí si es necesario
            }
        }
        
        return blogDTO;
    }
    
    private TiendaDTO obtenerTiendaPorId(Long tiendaId) {
        try {
            return tiendaClient.obtenerTiendaPorId(tiendaId);
        } catch (FeignException.NotFound e) {
            // Tienda no encontrada
            return null;
        } catch (Exception e) {
            // Error de conectividad u otro problema
            return null;
        }
    }

    public Blog guardarBlog(Blog blog){
        return blogRepository.save(blog);
    }

    public void eliminarBlog(Long id){
        blogRepository.deleteById(id);
    }

}
