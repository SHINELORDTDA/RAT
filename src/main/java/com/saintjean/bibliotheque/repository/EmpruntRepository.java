package com.saintjean.bibliotheque.repository;

import com.saintjean.bibliotheque.entity.Emprunt;
import com.saintjean.bibliotheque.entity.Emprunt.Statut;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface EmpruntRepository extends JpaRepository<Emprunt, Long> {

    List<Emprunt> findByStatut(Statut statut);

    List<Emprunt> findByMembreId(Long membreId);

    List<Emprunt> findByLivreId(Long livreId);

    // Emprunts en retard
    @Query("SELECT e FROM Emprunt e WHERE e.statut = 'EN_COURS' AND e.dateRetourPrevue < :aujourd_hui")
    List<Emprunt> findEmpruntsEnRetard(@Param("aujourd_hui") LocalDate aujourdhui);

    // Emprunts actifs d'un membre
    @Query("SELECT e FROM Emprunt e WHERE e.membre.id = :membreId AND e.statut = 'EN_COURS'")
    List<Emprunt> findEmpruntsActifsDuMembre(@Param("membreId") Long membreId);

    // Compter les emprunts par statut
    long countByStatut(Statut statut);

    // Vérifier si un membre a déjà emprunté un livre (en cours)
    @Query("SELECT COUNT(e) > 0 FROM Emprunt e WHERE e.membre.id = :membreId AND e.livre.id = :livreId AND e.statut = 'EN_COURS'")
    boolean existsEmpruntActif(@Param("membreId") Long membreId, @Param("livreId") Long livreId);
}