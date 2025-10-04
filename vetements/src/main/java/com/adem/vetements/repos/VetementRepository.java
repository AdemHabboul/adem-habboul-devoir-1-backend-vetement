package com.adem.vetements.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.adem.vetements.entities.Marque;
import com.adem.vetements.entities.Vetement;

public interface VetementRepository extends JpaRepository<Vetement, Long> {

    // Trouver les vêtements par nom exact
    List<Vetement> findByNomVetement(String nom);

    // Trouver les vêtements dont le nom contient une chaîne
    List<Vetement> findByNomVetementContains(String nom);

    
    @Query("SELECT v FROM Vetement v WHERE v.nomVetement LIKE %?1 AND v.prixVetement > ?2")
    List<Vetement> findByNomPrix(String nom, Double prix);

    // Trouver les vêtements associés à une marque donnée
    @Query("SELECT v FROM Vetement v WHERE v.marque = ?1")
    List<Vetement> findByMarque(Marque marque);

    // Trier les vêtements par nom (ordre croissant)
    List<Vetement> findByOrderByNomVetementAsc();


    @Query("SELECT v FROM Vetement v ORDER BY v.nomVetement ASC, v.prixVetement DESC")
    List<Vetement> trierVetementsNomsPrix();

    @Query("SELECT v FROM Vetement v WHERE v.marque.idMar = :id")
    List<Vetement> findByMarqueIdMar(@Param("id") Long id);
}
