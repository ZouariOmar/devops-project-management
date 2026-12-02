package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import tn.esprit.backend.dto.EquipeRequest;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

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

    @Test
    void readAndDeleteDelegateToService() {
        Equipe entity = new Equipe();
        when(service.getEquipeById(1L)).thenReturn(entity);
        when(service.getAllEquipes()).thenReturn(List.of(entity));

        assertSame(entity, controller.getEquipeById(1L));
        assertEquals(List.of(entity), controller.getAllEquipes());
        controller.deleteEquipe(1L);
        verify(service).deleteEquipe(1L);
    }

    @Test
    void relationEndpointsDelegateToService() {
        controller.getEquipesByEntreprise(2L);
        controller.assignEquipeToEntreprise(1L, 2L);
        controller.assignEquipeToProjet(1L, 3L);

        verify(service).getEquipesByEntreprise(2L);
        verify(service).assignEquipeToEntreprise(1L, 2L);
        verify(service).assignEquipeToProjet(1L, 3L);
    }
}
