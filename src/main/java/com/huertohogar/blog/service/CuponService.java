package com.huertohogar.blog.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.huertohogar.blog.DTO.CuponDTO;
import com.huertohogar.blog.DTO.BlogDTO;
import com.huertohogar.blog.model.Cupon;
import com.huertohogar.blog.model.Blog;
import com.huertohogar.blog.repository.CuponRepository;
import com.huertohogar.blog.repository.BlogRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class CuponService {

    @Autowired
    private CuponRepository cuponRepository;
    
    @Autowired
    private BlogRepository blogRepository;

    public List<Cupon> obtenerCupones(){
        return cuponRepository.findAll();
    }
    
    public List<CuponDTO> obtenerCuponesConBlog(){
        List<Cupon> cupones = cuponRepository.findAll();
        return cupones.stream().map(this::convertirACuponDTO).collect(Collectors.toList());
    }
    
    public Cupon guardarCupon(Cupon cupon){
        return cuponRepository.save(cupon);
    }
    
    public CuponDTO guardarCuponConBlog(CuponDTO cuponDTO){
        Cupon cupon = convertirACupon(cuponDTO);
        Cupon cuponGuardado = cuponRepository.save(cupon);
        return convertirACuponDTO(cuponGuardado);
    }
    
    public void eliminarCupon(Long id){
        cuponRepository.deleteById(id);
    }
    
    public List<Cupon> obtenerCuponesPorBlog(Long blogId){
        return cuponRepository.findByBlogId(blogId);
    }
    
    private CuponDTO convertirACuponDTO(Cupon cupon) {
        CuponDTO cuponDTO = new CuponDTO();
        cuponDTO.setId(cupon.getId());
        cuponDTO.setCodigo(cupon.getCodigo());
        cuponDTO.setNombre(cupon.getNombre());
        cuponDTO.setFechaCreacion(cupon.getFechaCreacion());
        cuponDTO.setFechaExpiracion(cupon.getFechaExpiracion());
        cuponDTO.setDestacado(cupon.getDestacado());
        cuponDTO.setPorcentajeDescuento(cupon.getPorcentajeDescuento());
        cuponDTO.setActivo(cupon.getActivo());
        
        // Convertir el blog asociado
        if (cupon.getBlog() != null) {
            BlogDTO blogDTO = new BlogDTO();
            blogDTO.setId(cupon.getBlog().getId());
            blogDTO.setTitulo(cupon.getBlog().getTitulo());
            blogDTO.setTipo(cupon.getBlog().getTipo());
            blogDTO.setFecha(cupon.getBlog().getFecha());
            blogDTO.setResumen(cupon.getBlog().getResumen());
            blogDTO.setDestacado(cupon.getBlog().getDestacado());
            blogDTO.setUrgente(cupon.getBlog().getUrgente());
            blogDTO.setActivo(cupon.getBlog().getActivo());
            blogDTO.setFechaPublicacion(cupon.getBlog().getFechaPublicacion());
            
            cuponDTO.setBlog(blogDTO);
            cuponDTO.setBlogId(cupon.getBlog().getId());
        }
        
        return cuponDTO;
    }
    
    private Cupon convertirACupon(CuponDTO cuponDTO) {
        Cupon cupon = new Cupon();
        cupon.setId(cuponDTO.getId());
        cupon.setCodigo(cuponDTO.getCodigo());
        cupon.setNombre(cuponDTO.getNombre());
        cupon.setFechaCreacion(cuponDTO.getFechaCreacion());
        cupon.setFechaExpiracion(cuponDTO.getFechaExpiracion());
        cupon.setDestacado(cuponDTO.getDestacado());
        cupon.setPorcentajeDescuento(cuponDTO.getPorcentajeDescuento());
        cupon.setActivo(cuponDTO.getActivo());
        
        // Buscar y asignar el blog
        if (cuponDTO.getBlogId() != null) {
            Blog blog = blogRepository.findById(cuponDTO.getBlogId())
                    .orElseThrow(() -> new RuntimeException("Blog no encontrado con ID: " + cuponDTO.getBlogId()));
            cupon.setBlog(blog);
        }
        
        return cupon;
    }
}
