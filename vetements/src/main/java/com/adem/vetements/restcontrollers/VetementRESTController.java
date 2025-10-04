package com.adem.vetements.restcontrollers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.adem.vetements.dto.VetementDTO;
import com.adem.vetements.entities.Vetement;
import com.adem.vetements.service.VetementService;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class VetementRESTController {
    @Autowired
    VetementService vetementService;
    @RequestMapping(path = "all", method = RequestMethod.GET)
    public List<VetementDTO> getAllVetements() {
        return vetementService.getAllVetements();
    }
    @RequestMapping(value = "/getbyid/{id}", method = RequestMethod.GET)
    public VetementDTO getVetementById(@PathVariable("id") Long id) {
        return vetementService.getVetement(id);
    }

    @RequestMapping(path = "/addvete", method = RequestMethod.POST)
    public VetementDTO createVetement(@RequestBody VetementDTO vetement) {
        return vetementService.saveVetement(vetement);
    }

    @RequestMapping(path = "/updatevete", method = RequestMethod.PUT)
    public Vetement updateVetement(@RequestBody VetementDTO vetement) {
        return vetementService.updateVetement(vetement);
    }

    @RequestMapping(value = "/delvete/{id}", method = RequestMethod.DELETE)
    public void deleteVetement(@PathVariable("id") Long id) {
        vetementService.deleteVetementById(id);
    }

    @RequestMapping(value = "/vetesmarque/{idMar}", method = RequestMethod.GET)
    public List<Vetement> getVetementsByMarqueId(@PathVariable("idMar") Long idMar) {
        return vetementService.findByMarqueIdMar(idMar);
    }

    @RequestMapping(value = "/vetesByName/{nom}", method = RequestMethod.GET)
    public List<Vetement> findByNomVetementContains(@PathVariable("nom") String nom) {
        return vetementService.findByNomVetementContains(nom);
    }
}
