package com.saintjean.bibliotheque.service;

import com.saintjean.bibliotheque.entity.Emprunt;
import com.saintjean.bibliotheque.repository.EmpruntRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpruntService {

    private final EmpruntRepository repo;
    private final LivreService livreService;

    public EmpruntService(EmpruntRepository repo, LivreService livreService) {
        this.repo = repo;
        this.livreService = livreService;
    }

    public List<Emprunt> getAll() {
        return repo.findAll();
    }

    public Emprunt save(Emprunt e) {

        // diminuer dispo livre
        if (e.getLivre() != null) {
            livreService.diminuerDisponibilite(e.getLivre().getId());
        }

        return repo.save(e);
    }
}