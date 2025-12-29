package com.spring_app.servicio;

import com.spring_app.entidad.Plato;
import com.spring_app.repositorio.PlatoRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlatoServicio {

    private final PlatoRepositorio platoRepositorio;

    public PlatoServicio(PlatoRepositorio platoRepositorio) {
        this.platoRepositorio = platoRepositorio;
    }

    public List<Plato> listar(String categoria) {
        if (categoria == null || categoria.trim().isEmpty()) {
            return platoRepositorio.findAll();
        }
        return platoRepositorio.findByCategoriaIgnoreCase(categoria.trim());
    }

    public Plato buscarPorId(Long id) {
        return platoRepositorio.findById(id).orElse(null);
    }

    public void guardar(Plato plato) {
        platoRepositorio.save(plato);
    }

    public void eliminar(Long id) {
        platoRepositorio.deleteById(id);
    }
}


