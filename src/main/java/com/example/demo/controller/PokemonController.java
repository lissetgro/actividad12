package com.example.demo.controller;

import com.example.demo.model.Pokemon;
import com.example.demo.repository.PokemonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class PokemonController {

    @Autowired
    private PokemonRepository repository;

    // Listar todos y preparar el formulario
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("lista", repository.findAll());
        
        // Solo creamos un nuevo Pokemon si no viene uno desde el método editar
        if (!model.containsAttribute("pokemon")) {
            model.addAttribute("pokemon", new Pokemon());
        }
        return "index";
    }

    // Guardar o Actualizar
    @PostMapping("/agregar")
    public String agregar(@ModelAttribute Pokemon pokemon) {
        // JPA reconoce automáticamente: si tiene ID actualiza, si no, crea.
        repository.save(pokemon);
        return "redirect:/";
    }

    // Eliminar
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/";
    }

    // Editar: Carga el objeto y lo envía de vuelta al index mediante una redirección flash
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, RedirectAttributes redirectAttrs) {
        Pokemon pokemon = repository.findById(id).orElse(null);
        
        if (pokemon != null) {
            // FlashAttribute permite que el objeto viaje a través de la redirección al "/"
            redirectAttrs.addFlashAttribute("pokemon", pokemon);
        }
        
        return "redirect:/";
    }
}