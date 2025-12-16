package com.gestorproyectos.dao;

import com.gestorproyectos.model.Proyecto;
import com.gestorproyectos.model.Usuario;
import com.gestorproyectos.repository.ProyectoRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class ProyectoDAO {

    private final ProyectoRepository repo;

    public ProyectoDAO(ProyectoRepository repo) {
        this.repo = repo;
    }

    public Proyecto crear(Proyecto p, Usuario gestor) {
        p.setFechaRadicacion(LocalDateTime.now());
        p.setFechaUltimaActualizacion(LocalDateTime.now());
        p.setGestorAsignado(gestor);
        return repo.save(p);
    }

    public List<Proyecto> listar() {
        return repo.findAll();
    }

    public Optional<Proyecto> buscarPorId(Long id) {
        return repo.findById(id);
    }

    public Proyecto guardar(Proyecto p) {
        p.setFechaUltimaActualizacion(LocalDateTime.now());
        return repo.save(p);
    }
}
