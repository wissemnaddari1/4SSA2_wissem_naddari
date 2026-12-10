package tn.esprit.backend.dto;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class RequestDtoTest {

    @Test
    void entrepriseRequestCopiesAllFields() {
        Entreprise e = new EntrepriseRequest(1L, "Esprit", "Ariana").toEntity();
        assertEquals(1L, e.getId());
        assertEquals("Esprit", e.getNom());
        assertEquals("Ariana", e.getAdresse());
    }

    @Test
    void projetRequestCopiesAllFields() {
        Projet p = new ProjetRequest(2L, "DevOps").toEntity();
        assertEquals(2L, p.getId());
        assertEquals("DevOps", p.getSujet());
    }

    @Test
    void equipeRequestLinksEntrepriseById() {
        Equipe eq = new EquipeRequest(3L, "Alpha", "Java", new RefId(7L)).toEntity();
        assertEquals(3L, eq.getId());
        assertEquals("Alpha", eq.getNom());
        assertEquals("Java", eq.getSpecialite());
        assertEquals(7L, eq.getEntreprise().getId());
    }

    @Test
    void equipeRequestWithoutEntreprise() {
        assertNull(new EquipeRequest(null, "Beta", "Angular", null).toEntity().getEntreprise());
        assertNull(new EquipeRequest(null, "Beta", "Angular", new RefId(null)).toEntity().getEntreprise());
    }

    @Test
    void projetDetailleRequestLinksProjetById() {
        LocalDate date = LocalDate.of(2026, 12, 10);
        ProjetDetaille pd = new ProjetDetailleRequest(4L, "Desc", "Spring", 1500.5, date, new RefId(9L)).toEntity();
        assertEquals(4L, pd.getId());
        assertEquals("Desc", pd.getDescription());
        assertEquals("Spring", pd.getTechnologie());
        assertEquals(1500.5, pd.getCoutProvisoire());
        assertEquals(date, pd.getDateDebut());
        assertEquals(9L, pd.getProjet().getId());
    }

    @Test
    void projetDetailleRequestWithoutProjet() {
        assertNull(new ProjetDetailleRequest(null, "D", "T", 1.0, null, null).toEntity().getProjet());
        assertNull(new ProjetDetailleRequest(null, "D", "T", 1.0, null, new RefId(null)).toEntity().getProjet());
    }
}
