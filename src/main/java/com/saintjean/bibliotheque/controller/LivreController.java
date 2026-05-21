package com.saintjean.bibliotheque.controller;

import com.saintjean.bibliotheque.entity.Livre;
import com.saintjean.bibliotheque.service.LivreService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/livres")
public class LivreController {

    private final LivreService livreService;

    public LivreController(LivreService livreService) {
        this.livreService = livreService;
    }

    @GetMapping
    public String listeLivres(Model model) {
        model.addAttribute("livres", livreService.getAll());
        return "livres/index";
    }

    @GetMapping("/nouveau")
    public String nouveauLivre(Model model) {
        model.addAttribute("livre", new Livre());
        return "livres/form";
    }

    @PostMapping("/save")
    public String saveLivre(@ModelAttribute Livre livre) {
        livreService.save(livre);
        return "redirect:/livres";
    }

    @GetMapping("/delete/{id}")
    public String deleteLivre(@PathVariable Long id) {
        livreService.delete(id);
        return "redirect:/livres";
    }
}