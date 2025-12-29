package com.spring_app.controlador;

import com.spring_app.entidad.Plato;
import com.spring_app.servicio.PlatoServicio;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/platos")
public class PlatoControlador {

    private final PlatoServicio platoServicio;

    public PlatoControlador(PlatoServicio platoServicio) {
        this.platoServicio = platoServicio;
    }

    @GetMapping
    public String listar(@RequestParam(value = "categoria", required = false) String categoria,
                         Model model) {
        model.addAttribute("platos", platoServicio.listar(categoria));
        model.addAttribute("categoria", categoria == null ? "" : categoria);
        return "platos/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("plato", new Plato());
        return "platos/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("plato") Plato plato,
                          BindingResult result,
                          RedirectAttributes redirect) {

        if (result.hasErrors()) {
            return "platos/formulario";
        }

        platoServicio.guardar(plato);
        redirect.addFlashAttribute("msg", "Plato guardado correctamente");
        return "redirect:/platos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model, RedirectAttributes redirect) {
        Plato encontrado = platoServicio.buscarPorId(id);
        if (encontrado == null) {
            redirect.addFlashAttribute("msgError", "No se encontró el plato con ID " + id);
            return "redirect:/platos";
        }
        model.addAttribute("plato", encontrado);
        return "platos/formulario";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirect) {
        platoServicio.eliminar(id);
        redirect.addFlashAttribute("msg", "Plato eliminado");
        return "redirect:/platos";
    }
}


