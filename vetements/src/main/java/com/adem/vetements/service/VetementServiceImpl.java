package com.adem.vetements.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.adem.vetements.dto.VetementDTO;
import com.adem.vetements.entities.Marque;
import com.adem.vetements.entities.Vetement;
import com.adem.vetements.repos.MarqueRepository;
import com.adem.vetements.repos.VetementRepository;

@Service
public class VetementServiceImpl implements VetementService {

    @Autowired
    private VetementRepository vetementRepository;

    @Autowired
    private MarqueRepository marqueRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public VetementDTO saveVetement(VetementDTO v) {
        return convertEntityToDto(vetementRepository.save(convertDtoToEntity(v)));
    }

    @Override
    public Vetement updateVetement(VetementDTO v) {
        return vetementRepository.save(convertDtoToEntity(v));
    }

    @Override
    public void deleteVetement(Vetement v) {
        vetementRepository.delete(v);
    }

    @Override
    public void deleteVetementById(Long id) {
        vetementRepository.deleteById(id);
    }

    @Override
    public VetementDTO getVetement(Long id) {
        return convertEntityToDto(vetementRepository.findById(id).orElse(null));
    }

    @Override
    public List<VetementDTO> getAllVetements() {
        return vetementRepository.findAll().stream()
            .map(this::convertEntityToDto)
            .collect(Collectors.toList());
    }

    @Override
    public Page<Vetement> getAllVetementsParPage(int page, int size) {
        return vetementRepository.findAll(PageRequest.of(page, size));
    }

    @Override
    public List<Vetement> findByNomVetement(String nom) {
        return vetementRepository.findByNomVetement(nom);
    }

    @Override
    public List<Vetement> findByNomVetementContains(String nom) {
        return vetementRepository.findByNomVetementContains(nom);
    }

    @Override
    public List<Vetement> findByNomPrix(String nom, Double prix) {
        return vetementRepository.findByNomPrix(nom, prix);
    }

    @Override
    public List<Vetement> findByMarque(Marque marque) {
        return vetementRepository.findByMarque(marque);
    }

    @Override
    public List<Vetement> findByMarqueIdMar(Long id) {
        return vetementRepository.findByMarqueIdMar(id);
    }

    @Override
    public List<Vetement> findByOrderByNomVetementAsc() {
        return vetementRepository.findByOrderByNomVetementAsc();
    }

    @Override
    public List<Vetement> trierVetementsNomsPrix() {
        return vetementRepository.trierVetementsNomsPrix();
    }

    @Override
    public List<Marque> getAllMarques() {
        return marqueRepository.findAll();
    }

    @Override
    public Vetement convertDtoToEntity(VetementDTO vetementDto) {
        return modelMapper.map(vetementDto, Vetement.class);
    }

    @Override
    public VetementDTO convertEntityToDto(Vetement vetement) {
        return modelMapper.map(vetement, VetementDTO.class);
    }
}
