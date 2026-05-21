package com.saintjean.bibliotheque.service;

import com.saintjean.bibliotheque.entity.Livre;
import com.saintjean.bibliotheque.repository.LivreRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivreService {

    private final LivreRepository repo;

    public LivreService(LivreRepository repo) {
        this.repo = repo;
    }

    public List<Livre> getAll() {
        return repo.findAll();
    }

    public Livre save(Livre livre) {
        return repo.save(livre);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    // ✅ AJOUT IMPORTANT POUR EMPRUNT
    public void diminuerDisponibilite(Long id) {
        Livre livre = repo.findById(id).orElse(null);
        if (livre != null) {
            livre.setDisponible(false);
            repo.save(livre);
        }
    }

    public void augmenterDisponibilite(Long id) {
        Livre livre = repo.findById(id).orElse(null);
        if (livre != null) {
            livre.setDisponible(true);
            repo.save(livre);
        }
    }
}