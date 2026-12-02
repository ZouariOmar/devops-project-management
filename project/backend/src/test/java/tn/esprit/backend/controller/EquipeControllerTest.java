package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import tn.esprit.backend.dto.EquipeRequest;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class EquipeControllerTest {

    private final IEquipeService service = mock(IEquipeService.class);
    private final EquipeController controller = new EquipeController(service);

    @Test
    void addPassesRequestFieldsToService() {
        controller.addEquipe(new EquipeRequest(1L, "Ops", "DevOps", new EquipeRequest.EntrepriseRef(2L)));

        ArgumentCaptor<Equipe> captor = ArgumentCaptor.forClass(Equipe.class);
        verify(service).addEquipe(captor.capture());
        Equipe entity = captor.getValue();
        assertEquals(1L, entity.getId());
        assertEquals("Ops", entity.getNom());
        assertEquals("DevOps", entity.getSpecialite());
        assertEquals(2L, entity.getEntreprise().getId());
    }

    @Test
    void updatePassesRequestFieldsToService() {
        controller.updateEquipe(new EquipeRequest(1L, "Ops", "DevOps", new EquipeRequest.EntrepriseRef(2L)));

        ArgumentCaptor<Equipe> captor = ArgumentCaptor.forClass(Equipe.class);
        verify(service).updateEquipe(captor.capture());
        Equipe entity = captor.getValue();
        assertEquals(1L, entity.getId());
        assertEquals("Ops", entity.getNom());
        assertEquals("DevOps", entity.getSpecialite());
        assertEquals(2L, entity.getEntreprise().getId());
    }

    @Test
    void addKeepsCompanyEmptyWhenNotProvided() {
        controller.addEquipe(new EquipeRequest(null, "Ops", "DevOps", null));

        ArgumentCaptor<Equipe> captor = ArgumentCaptor.forClass(Equipe.class);
        verify(service).addEquipe(captor.capture());
        assertNull(captor.getValue().getEntreprise());
    }
}
