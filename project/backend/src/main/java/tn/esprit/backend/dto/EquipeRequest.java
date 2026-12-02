package tn.esprit.backend.dto;

import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Entreprise;

public record EquipeRequest(Long id, String nom, String specialite, EntrepriseRef entreprise) {

    public Equipe toEntity() {
        Equipe entity = new Equipe();
        entity.setId(id);
        entity.setNom(nom);
        entity.setSpecialite(specialite);

        if (entreprise != null) {
            Entreprise reference = new Entreprise();
            reference.setId(entreprise.id());
            entity.setEntreprise(reference);
        }
        return entity;
    }

    /** Existing company, identified by its id only. */
    public record EntrepriseRef(Long id) {
    }
}
