
package com.ejemplo.articulos.controller;

import com.ejemplo.articulos.model.Articulo;
import com.ejemplo.articulos.service.ArticuloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*") // Permite solicitudes desde cualquier origen (CORS)
@RestController // Expone métodos como API REST-> le decimos al "articuloController" que es un controlador, es decir maneja las peticiones http de artículos
@RequestMapping("/api/articulos") // Ruta base-> desde que dirección accede la gente de front para pedirnos la info o grabar la info (endpoint)
public class ArticuloController {

	//a traves de la clase servicio creo un objeto, que usa el controlador
    private final ArticuloService articuloService;

    //como no se instancia el servicio (se inyecta), permite que si se quiere cambiar el mismo se pueda hacer, por parametros, por ejemplo con un serivcio
    //de pruebas con valores harcodeados, para probar el controlador
    @Autowired
    public ArticuloController(ArticuloService articuloService) {
        this.articuloService = articuloService;
    }

    //metodo para listar articulos-> necesario para que el controlador sepa que es lo que le pide el front (todos los metodos de abajo tmb necesarios para el controlador)
    @GetMapping
    public List<Articulo> listar() {
        return articuloService.listarArticulos();//le pide al servicio y lo retorna
    }

    @GetMapping("/{id}")
    public ResponseEntity<Articulo> obtenerPorId(@PathVariable Long id) {
        return articuloService.obtenerArticuloPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Articulo crear(@RequestBody Articulo articulo) {
        return articuloService.guardarArticulo(articulo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Articulo> actualizar(@PathVariable Long id, @RequestBody Articulo articulo) {
        if (articuloService.obtenerArticuloPorId(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(articuloService.actualizarArticulo(id, articulo));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (articuloService.obtenerArticuloPorId(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        articuloService.eliminarArticulo(id);
        return ResponseEntity.noContent().build();
    }
}
