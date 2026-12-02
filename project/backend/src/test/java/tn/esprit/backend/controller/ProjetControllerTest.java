package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import tn.esprit.backend.dto.ProjetRequest;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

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

    @Test
    void readAndDeleteDelegateToService() {
        Projet entity = new Projet();
        when(service.getProjetById(1L)).thenReturn(entity);
        when(service.getAllProjets()).thenReturn(List.of(entity));

        assertSame(entity, controller.getProjetById(1L));
        assertEquals(List.of(entity), controller.getAllProjets());
        controller.deleteProjet(1L);
        verify(service).deleteProjet(1L);
    }
}
