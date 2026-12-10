package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import tn.esprit.backend.dto.EntrepriseRequest;
import tn.esprit.backend.dto.EquipeRequest;
import tn.esprit.backend.dto.ProjetDetailleRequest;
import tn.esprit.backend.dto.ProjetRequest;
import tn.esprit.backend.dto.RefId;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IEntrepriseService;
import tn.esprit.backend.service.IEquipeService;
import tn.esprit.backend.service.IProjetDetailleService;
import tn.esprit.backend.service.IProjetService;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/** Tests unitaires des controleurs : le DTO recu est converti en entite puis transmis au service. */
class ControllersTest {

    @Test
    void entrepriseAddAndUpdate() {
        IEntrepriseService service = mock(IEntrepriseService.class);
        when(service.addEntreprise(any())).thenAnswer(i -> i.getArgument(0));
        when(service.updateEntreprise(any())).thenAnswer(i -> i.getArgument(0));
        EntrepriseController controller = new EntrepriseController(service);

        assertEquals("Esprit", controller.addEntreprise(new EntrepriseRequest(null, "Esprit", "Ariana")).getNom());
        assertEquals(5L, controller.updateEntreprise(new EntrepriseRequest(5L, "Esprit 2", "Tunis")).getId());

        ArgumentCaptor<Entreprise> captor = ArgumentCaptor.forClass(Entreprise.class);
        verify(service).updateEntreprise(captor.capture());
        assertEquals("Tunis", captor.getValue().getAdresse());
    }

    @Test
    void equipeAddAndUpdate() {
        IEquipeService service = mock(IEquipeService.class);
        when(service.addEquipe(any())).thenAnswer(i -> i.getArgument(0));
        when(service.updateEquipe(any())).thenAnswer(i -> i.getArgument(0));
        EquipeController controller = new EquipeController(service);

        Equipe added = controller.addEquipe(new EquipeRequest(null, "Alpha", "Java", new RefId(1L)));
        assertEquals(1L, added.getEntreprise().getId());
        assertEquals("Beta", controller.updateEquipe(new EquipeRequest(2L, "Beta", "Angular", null)).getNom());
    }

    @Test
    void projetAddAndUpdate() {
        IProjetService service = mock(IProjetService.class);
        when(service.addProjet(any())).thenAnswer(i -> i.getArgument(0));
        when(service.updateProjet(any())).thenAnswer(i -> i.getArgument(0));
        ProjetController controller = new ProjetController(service);

        assertEquals("DevOps", controller.addProjet(new ProjetRequest(null, "DevOps")).getSujet());
        Projet updated = controller.updateProjet(new ProjetRequest(3L, "CI/CD"));
        assertEquals(3L, updated.getId());
    }

    @Test
    void projetDetailleAddAndUpdate() {
        IProjetDetailleService service = mock(IProjetDetailleService.class);
        when(service.addProjetDetaille(any())).thenAnswer(i -> i.getArgument(0));
        when(service.updateProjetDetaille(any())).thenAnswer(i -> i.getArgument(0));
        ProjetDetailleController controller = new ProjetDetailleController(service);

        ProjetDetaille added = controller.addProjetDetaille(
                new ProjetDetailleRequest(null, "D", "Spring", 100.0, LocalDate.of(2026, 1, 1), new RefId(4L)));
        assertEquals(4L, added.getProjet().getId());
        assertEquals("Angular", controller.updateProjetDetaille(
                new ProjetDetailleRequest(6L, "D2", "Angular", 50.0, null, null)).getTechnologie());
    }
}
