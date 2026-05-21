package com.saintjean.bibliotheque.controller;

import com.saintjean.bibliotheque.entity.Membre;
import com.saintjean.bibliotheque.service.MembreService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/membres")
public class MembreController {

    private final MembreService membreService;

    public MembreController(MembreService membreService) {
        this.membreService = membreService;
    }

    @GetMapping
    public String listeMembres(Model model) {
        model.addAttribute("membres", membreService.getAll());
        return "membres/index";
    }

    @GetMapping("/nouveau")
    public String nouveauMembre(Model model) {
        model.addAttribute("membre", new Membre());
        return "membres/form";
    }

    @PostMapping("/save")
    public String saveMembre(@ModelAttribute Membre membre) {
        membreService.save(membre);
        return "redirect:/membres";
    }

    @GetMapping("/delete/{id}")
    public String deleteMembre(@PathVariable Long id) {
        membreService.delete(id);
        return "redirect:/membres";
    }
}