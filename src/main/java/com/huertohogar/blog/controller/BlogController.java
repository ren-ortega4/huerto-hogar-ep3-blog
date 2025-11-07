package com.huertohogar.blog.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.huertohogar.blog.DTO.BlogDTO;
import com.huertohogar.blog.model.Blog;
import com.huertohogar.blog.service.BlogService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
@RequestMapping("/api/v1/blog")
public class BlogController {

    @Autowired
    private BlogService blogService;
    
    // Obtener todos los blogs (solo entidades básicas)
    @GetMapping
    @Operation(summary = "Obtener todos los blogs", description = "Devuelve una lista de todos los blogs disponibles.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de blogs obtenida exitosamente",
                     content = @Content(mediaType = "application/json", schema = @Schema(implementation = Blog.class),
                     examples = @ExampleObject(value = "[{\"id\":1,\"titulo\":\"Blog 1\",\"contenido\":\"Contenido del blog 1\",\"tiendaId\":101},{\"id\":2,\"titulo\":\"Blog 2\",\"contenido\":\"Contenido del blog 2\",\"tiendaId\":102}]"))),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<List<Blog>> obtenerTodosLosBlogs() {
        try {
            List<Blog> blogs = blogService.obtenerBlogs();
            return ResponseEntity.ok(blogs);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // Obtener todos los blogs con información de tienda (via OpenFeign)
    @GetMapping("/con-tienda")
    @Operation(summary = "Obtener todos los blogs con información de tienda", description = "Devuelve una lista de todos los blogs junto con la información de la tienda asociada.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de blogs con información de tienda obtenida exitosamente",
                     content = @Content(mediaType = "application/json", schema = @Schema(implementation = BlogDTO.class),
                     examples = @ExampleObject(value = "[{\"id\":1,\"titulo\":\"Blog 1\",\"contenido\":\"Contenido del blog 1\",\"tienda\":{\"id\":101,\"nombre\":\"Tienda A\",\"direccion\":\"Calle 123\"}},{\"id\":2,\"titulo\":\"Blog 2\",\"contenido\":\"Contenido del blog 2\",\"tienda\":{\"id\":102,\"nombre\":\"Tienda B\",\"direccion\":\"Avenida 456\"}}]"))),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<List<BlogDTO>> obtenerBlogsConTienda() {
        try {
            List<BlogDTO> blogs = blogService.obtenerBlogsConTienda();
            return ResponseEntity.ok(blogs);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // Obtener un blog específico por ID (solo entidad básica)
    @GetMapping("/{id}")
    @Operation(summary = "Obtener un blog por ID", description = "Devuelve un blog específico por su ID.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Blog obtenido exitosamente",
                     content = @Content(mediaType = "application/json", schema = @Schema(implementation = Blog.class),
                     examples = @ExampleObject(value = "{\"id\":1,\"titulo\":\"Blog 1\",\"contenido\":\"Contenido del blog 1\",\"tiendaId\":101}"))),
        @ApiResponse(responseCode = "404", description = "Blog no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<Blog> obtenerBlogPorId(@PathVariable Long id) {
        try {
            Blog blog = blogService.obtenerBlogPorId(id);
            if (blog != null) {
                return ResponseEntity.ok(blog);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // Crear un nuevo blog
    @PostMapping
    @Operation(summary = "Crear un nuevo blog", description = "Crea un nuevo blog en el sistema.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Blog creado exitosamente",
                     content = @Content(mediaType = "application/json", schema = @Schema(implementation = Blog.class),
                     examples = @ExampleObject(value = "{\"id\":3,\"titulo\":\"Blog 3\",\"contenido\":\"Contenido del blog 3\",\"tiendaId\":103}"))),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<Blog> crearBlog(@RequestBody Blog blog) {
        try {
            Blog blogCreado = blogService.guardarBlog(blog);
            return ResponseEntity.status(HttpStatus.CREATED).body(blogCreado);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // Actualizar un blog existente
    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un blog existente", description = "Actualiza un blog existente en el sistema.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Blog actualizado exitosamente",
                     content = @Content(mediaType = "application/json", schema = @Schema(implementation = Blog.class),
                     examples = @ExampleObject(value = "{\"id\":1,\"titulo\":\"Blog 1 Actualizado\",\"contenido\":\"Contenido actualizado del blog 1\",\"tiendaId\":101}"))),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<Blog> actualizarBlog(@PathVariable Long id, @RequestBody Blog blog) {
        try {
            blog.setId(id);
            Blog blogActualizado = blogService.guardarBlog(blog);
            return ResponseEntity.ok(blogActualizado);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // Eliminar un blog
    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un blog", description = "Elimina un blog existente en el sistema.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Blog eliminado exitosamente"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<Void> eliminarBlog(@PathVariable Long id) {
        try {
            blogService.eliminarBlog(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // Obtener blogs por tienda ID
    @GetMapping("/tienda/{tiendaId}")
    @Operation(summary = "Obtener blogs por tienda ID", description = "Obtiene todos los blogs asociados a una tienda específica.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de blogs obtenida exitosamente",
                     content = @Content(mediaType = "application/json", schema = @Schema(implementation = Blog.class),
                     examples = @ExampleObject(value = "[{\"id\":1,\"titulo\":\"Blog 1\",\"contenido\":\"Contenido del blog 1\",\"tiendaId\":101},{\"id\":3,\"titulo\":\"Blog 3\",\"contenido\":\"Contenido del blog 3\",\"tiendaId\":101}]"))),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<List<Blog>> obtenerBlogsPorTienda(@PathVariable Long tiendaId) {
        try {
            List<Blog> blogs = blogService.obtenerBlogsPorTienda(tiendaId);
            return ResponseEntity.ok(blogs);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // Obtener blogs destacados
    @GetMapping("/destacados")
    @Operation(summary = "Obtener blogs destacados", description = "Obtiene todos los blogs destacados.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de blogs destacados obtenida exitosamente",
                     content = @Content(mediaType = "application/json", schema = @Schema(implementation = Blog.class),
                     examples = @ExampleObject(value = "[{\"id\":2,\"titulo\":\"Blog Destacado 1\",\"contenido\":\"Contenido del blog destacado 1\",\"tiendaId\":102},{\"id\":4,\"titulo\":\"Blog Destacado 2\",\"contenido\":\"Contenido del blog destacado 2\",\"tiendaId\":103}]"))),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<List<Blog>> obtenerBlogsDestacados() {
        try {
            List<Blog> blogs = blogService.obtenerBlogsDestacados();
            return ResponseEntity.ok(blogs);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // Obtener blogs urgentes
    @GetMapping("/urgentes")
    @Operation(summary = "Obtener blogs urgentes", description = "Obtiene todos los blogs urgentes.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de blogs urgentes obtenida exitosamente",
                     content = @Content(mediaType = "application/json", schema = @Schema(implementation = Blog.class),
                     examples = @ExampleObject(value = "[{\"id\":5,\"titulo\":\"Blog Urgente 1\",\"contenido\":\"Contenido del blog urgente 1\",\"tiendaId\":104},{\"id\":6,\"titulo\":\"Blog Urgente 2\",\"contenido\":\"Contenido del blog urgente 2\",\"tiendaId\":105}]"))),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<List<Blog>> obtenerBlogsUrgentes() {
        try {
            List<Blog> blogs = blogService.obtenerBlogsUrgentes();
            return ResponseEntity.ok(blogs);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // Obtener blogs activos
    @GetMapping("/activos")
    @Operation(summary = "Obtener blogs activos", description = "Obtiene todos los blogs activos.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de blogs activos obtenida exitosamente",
                     content = @Content(mediaType = "application/json", schema = @Schema(implementation = Blog.class),
                     examples = @ExampleObject(value = "[{\"id\":7,\"titulo\":\"Blog Activo 1\",\"contenido\":\"Contenido del blog activo 1\",\"tiendaId\":106},{\"id\":8,\"titulo\":\"Blog Activo 2\",\"contenido\":\"Contenido del blog activo 2\",\"tiendaId\":107}]"))),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<List<Blog>> obtenerBlogsActivos() {
        try {
            List<Blog> blogs = blogService.obtenerBlogsActivos();
            return ResponseEntity.ok(blogs);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
