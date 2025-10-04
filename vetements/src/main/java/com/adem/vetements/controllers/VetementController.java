package com.adem.vetements.controllers;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.adem.vetements.dto.VetementDTO;
import com.adem.vetements.entities.Marque;
import com.adem.vetements.entities.Vetement;
import com.adem.vetements.service.VetementService;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Controller
public class VetementController {

    @Autowired
    private VetementService vetementService;

    @RequestMapping("/listeVetements")
    public String listeVetements(ModelMap modelMap,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "5") int size) {

        Page<Vetement> vetements = vetementService.getAllVetementsParPage(page, size);
        modelMap.addAttribute("vetements", vetements);
        modelMap.addAttribute("pages", new int[vetements.getTotalPages()]);
        modelMap.addAttribute("currentPage", page);
        modelMap.addAttribute("size", size);
        return "listeVetements";
    }

    @RequestMapping("/showCreate")
    public String showCreate(ModelMap modelMap,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "5") int size) {

        List<Marque> marques = vetementService.getAllMarques();
        modelMap.addAttribute("vetement", new Vetement());
        modelMap.addAttribute("mode", "new");
        modelMap.addAttribute("marques", marques);
        modelMap.addAttribute("page", page);
        modelMap.addAttribute("size", size);
        return "formVetement";
    }

    @RequestMapping("/saveVetement")
    public String saveVetement(@Valid @ModelAttribute("vetement") VetementDTO vetement,
                               BindingResult bindingResult,
                               @RequestParam(name = "dateCreation", defaultValue = "") String dateStr,
                               @RequestParam(name = "page", defaultValue = "0") int page,
                               @RequestParam(name = "size", defaultValue = "5") int size,
                               ModelMap modelMap) throws ParseException {

        // Handle date conversion
        if (!dateStr.isEmpty()) {
            try {
                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
                dateFormat.setLenient(false);
                Date dateCreation = dateFormat.parse(dateStr);
                vetement.setDateCreation(dateCreation);
            } catch (ParseException e) {
                bindingResult.rejectValue("dateCreation", "error.vetement", "Format de date invalide (yyyy-MM-dd)");
            }
        }

        List<Marque> marques = vetementService.getAllMarques();
        modelMap.addAttribute("marques", marques);
        modelMap.addAttribute("mode", vetement.getIdVetement() == null ? "new" : "edit");
        modelMap.addAttribute("page", page);
        modelMap.addAttribute("size", size);

        if (bindingResult.hasErrors()) {
            return "formVetement";
        }

        vetementService.saveVetement(vetement);
        return "redirect:/listeVetements?page=" + page + "&size=" + size;
    }

    @RequestMapping("/supprimerVetement")
    public String supprimerVetement(@RequestParam("id") Long id,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "5") int size) {
        vetementService.deleteVetementById(id);
        return "redirect:/listeVetements?page=" + page + "&size=" + size;
    }

    @RequestMapping("/modifierVetement")
    public String editerVetement(@RequestParam("id") Long id,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "5") int size,
            ModelMap modelMap) {

        VetementDTO vetement = vetementService.getVetement(id);
        List<Marque> marques = vetementService.getAllMarques();
        modelMap.addAttribute("vetement", vetement);
        modelMap.addAttribute("mode", "edit");
        modelMap.addAttribute("marques", marques);
        modelMap.addAttribute("page", page);
        modelMap.addAttribute("size", size);
        return "formVetement";
    }

    @GetMapping("/accessDenied")
    public String error() {
        return "accessDenied";
    }
}
