package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import tn.esprit.backend.dto.EntrepriseRequest;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class EntrepriseControllerTest {

    private final IEntrepriseService service = mock(IEntrepriseService.class);
    private final EntrepriseController controller = new EntrepriseController(service);

    @Test
    void addPassesRequestFieldsToService() {
        controller.addEntreprise(new EntrepriseRequest(1L, "Esprit", "Tunis"));

        ArgumentCaptor<Entreprise> captor = ArgumentCaptor.forClass(Entreprise.class);
        verify(service).addEntreprise(captor.capture());
        Entreprise entity = captor.getValue();
        assertEquals(1L, entity.getId());
        assertEquals("Esprit", entity.getNom());
        assertEquals("Tunis", entity.getAdresse());
    }

    @Test
    void updatePassesRequestFieldsToService() {
        controller.updateEntreprise(new EntrepriseRequest(1L, "Esprit", "Tunis"));

        ArgumentCaptor<Entreprise> captor = ArgumentCaptor.forClass(Entreprise.class);
        verify(service).updateEntreprise(captor.capture());
        Entreprise entity = captor.getValue();
        assertEquals(1L, entity.getId());
        assertEquals("Esprit", entity.getNom());
        assertEquals("Tunis", entity.getAdresse());
    }
}
