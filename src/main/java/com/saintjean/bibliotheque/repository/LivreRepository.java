package com.saintjean.bibliotheque.repository;

import com.saintjean.bibliotheque.entity.Livre;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface LivreRepository extends JpaRepository<Livre, Long> {

    Optional<Livre> findByIsbn(String isbn);

    List<Livre> findByTitreContainingIgnoreCase(String titre);

    List<Livre> findByAuteurContainingIgnoreCase(String auteur);

    List<Livre> findByGenre(String genre);

    List<Livre> findByNbDisponiblesGreaterThan(Integer nb);

    // Recherche multicritères JPQL
    @Query("SELECT l FROM Livre l WHERE " +
            "(:titre IS NULL OR LOWER(l.titre) LIKE LOWER(CONCAT('%', :titre, '%'))) AND " +
            "(:auteur IS NULL OR LOWER(l.auteur) LIKE LOWER(CONCAT('%', :auteur, '%'))) AND " +
            "(:genre IS NULL OR l.genre = :genre)")
    List<Livre> rechercher(@Param("titre") String titre,
                           @Param("auteur") String auteur,
                           @Param("genre") String genre);

    // Pagination
    Page<Livre> findAll(Pageable pageable);

    // Livres disponibles avec pagination
    Page<Livre> findByNbDisponiblesGreaterThan(Integer nb, Pageable pageable);

    // Compter les livres disponibles
    long countByNbDisponiblesGreaterThan(Integer nb);
}