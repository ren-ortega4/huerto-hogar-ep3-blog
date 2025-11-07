package com.huertohogar.blog.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.huertohogar.blog.model.Cupon;

@Repository
public interface CuponRepository extends JpaRepository<Cupon, Long>{
    
    List<Cupon> findByBlogId(Long blogId);
}
