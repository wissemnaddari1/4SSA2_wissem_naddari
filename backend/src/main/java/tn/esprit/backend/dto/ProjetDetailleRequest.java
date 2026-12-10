package tn.esprit.backend.dto;

import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;

import java.time.LocalDate;

/** Donnees acceptees par l'API pour creer ou modifier un projet detaille (projet passe par son id). */
public record ProjetDetailleRequest(Long id, String description, String technologie,
                                    Double coutProvisoire, LocalDate dateDebut, RefId projet) {

    public ProjetDetaille toEntity() {
        ProjetDetaille projetDetaille = new ProjetDetaille();
        projetDetaille.setId(id);
        projetDetaille.setDescription(description);
        projetDetaille.setTechnologie(technologie);
        projetDetaille.setCoutProvisoire(coutProvisoire);
        projetDetaille.setDateDebut(dateDebut);
        if (projet != null && projet.id() != null) {
            Projet ref = new Projet();
            ref.setId(projet.id());
            projetDetaille.setProjet(ref);
        }
        return projetDetaille;
    }
}
