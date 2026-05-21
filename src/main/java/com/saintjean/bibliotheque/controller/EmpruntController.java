package com.saintjean.bibliotheque.controller;

import com.saintjean.bibliotheque.entity.Emprunt;
import com.saintjean.bibliotheque.service.EmpruntService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/emprunts")
public class EmpruntController {

    private final EmpruntService empruntService;

    public EmpruntController(EmpruntService empruntService) {
        this.empruntService = empruntService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("emprunts", empruntService.getAll());
        return "emprunts/index";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Emprunt emprunt) {
        empruntService.save(emprunt);
        return "redirect:/emprunts";
    }
}