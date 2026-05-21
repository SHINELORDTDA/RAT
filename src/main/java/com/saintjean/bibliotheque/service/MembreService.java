package com.saintjean.bibliotheque.service;

import com.saintjean.bibliotheque.entity.Membre;
import com.saintjean.bibliotheque.repository.MembreRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MembreService {

    private final MembreRepository repo;

    public MembreService(MembreRepository repo) {
        this.repo = repo;
    }

    public List<Membre> getAll() {
        return repo.findAll();
    }

    public Membre save(Membre membre) {
        return repo.save(membre);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}