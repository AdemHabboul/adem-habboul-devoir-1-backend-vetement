package com.adem.vetements.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.adem.vetements.dto.VetementDTO;
import com.adem.vetements.entities.Marque;
import com.adem.vetements.entities.Vetement;

public interface VetementService {

    // CRUD Operations
    VetementDTO saveVetement(VetementDTO v);
    Vetement updateVetement(VetementDTO v);
    void deleteVetement(Vetement v);
    void deleteVetementById(Long id);
    VetementDTO getVetement(Long id);
    List<VetementDTO> getAllVetements();

    // Pagination
    Page<Vetement> getAllVetementsParPage(int page, int size);

    // Search methods
    List<Vetement> findByNomVetement(String nom);
    List<Vetement> findByNomVetementContains(String nom);
    List<Vetement> findByNomPrix(String nom, Double prix);

    // Marque methods
    List<Vetement> findByMarque(Marque marque);
    List<Vetement> findByMarqueIdMar(Long id);
    List<Marque> getAllMarques();

    // Sorting methods
    List<Vetement> findByOrderByNomVetementAsc();
    List<Vetement> trierVetementsNomsPrix();

    // DTO Conversion
    VetementDTO convertEntityToDto(Vetement vetement);
    Vetement convertDtoToEntity(VetementDTO vetementDto);
}
