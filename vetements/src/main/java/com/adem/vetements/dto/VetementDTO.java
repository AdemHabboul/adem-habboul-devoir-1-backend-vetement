package com.adem.vetements.dto;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import com.adem.vetements.entities.Marque;

import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VetementDTO {
    private Long idVetement;
    private String nomVetement;
    private Double prixVetement;
    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @PastOrPresent    
    private Date dateCreation;
    private Marque marque;
}
