package tn.esprit.backend.dto;

import tn.esprit.backend.entity.ProjetDetaille;
import java.time.LocalDate;

public record ProjetDetailleRequest(Long id, String description, String technologie, Double coutProvisoire, LocalDate dateDebut) {

    public ProjetDetaille toEntity() {
        ProjetDetaille entity = new ProjetDetaille();
        entity.setId(id);
        entity.setDescription(description);
        entity.setTechnologie(technologie);
        entity.setCoutProvisoire(coutProvisoire);
        entity.setDateDebut(dateDebut);
        return entity;
    }
}
