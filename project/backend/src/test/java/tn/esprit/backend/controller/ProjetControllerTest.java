package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import tn.esprit.backend.dto.ProjetRequest;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class ProjetControllerTest {

    private final IProjetService service = mock(IProjetService.class);
    private final ProjetController controller = new ProjetController(service);

    @Test
    void addPassesRequestFieldsToService() {
        controller.addProjet(new ProjetRequest(1L, "DevOps"));

        ArgumentCaptor<Projet> captor = ArgumentCaptor.forClass(Projet.class);
        verify(service).addProjet(captor.capture());
        Projet entity = captor.getValue();
        assertEquals(1L, entity.getId());
        assertEquals("DevOps", entity.getSujet());
    }

    @Test
    void updatePassesRequestFieldsToService() {
        controller.updateProjet(new ProjetRequest(1L, "DevOps"));

        ArgumentCaptor<Projet> captor = ArgumentCaptor.forClass(Projet.class);
        verify(service).updateProjet(captor.capture());
        Projet entity = captor.getValue();
        assertEquals(1L, entity.getId());
        assertEquals("DevOps", entity.getSujet());
    }
}
