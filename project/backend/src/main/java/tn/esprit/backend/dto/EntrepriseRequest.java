package tn.esprit.backend.dto;

import tn.esprit.backend.entity.Entreprise;

public record EntrepriseRequest(Long id, String nom, String adresse) {

    public Entreprise toEntity() {
        Entreprise entity = new Entreprise();
        entity.setId(id);
        entity.setNom(nom);
        entity.setAdresse(adresse);
        return entity;
    }
}
