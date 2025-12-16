package com.gestorproyectos.controller;

import com.gestorproyectos.dao.ProyectoDAO;
import com.gestorproyectos.model.Proyecto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/proyectos")
public class ProyectoController {

    private final ProyectoDAO proyectoDAO;

    public ProyectoController(ProyectoDAO proyectoDAO) {
        this.proyectoDAO = proyectoDAO;
    }

    // GET http://localhost:8081/api/proyectos
    @GetMapping
    public ResponseEntity<List<Proyecto>> listar() {
        return ResponseEntity.ok(proyectoDAO.listar());
    }

    // GET http://localhost:8081/api/proyectos/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Proyecto> detalle(@PathVariable("id") Long id) {
        return proyectoDAO.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
