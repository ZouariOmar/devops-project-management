package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import tn.esprit.backend.dto.EntrepriseRequest;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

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

    @Test
    void readAndDeleteDelegateToService() {
        Entreprise entity = new Entreprise();
        when(service.getEntrepriseById(1L)).thenReturn(entity);
        when(service.getAllEntreprises()).thenReturn(List.of(entity));

        assertSame(entity, controller.getEntrepriseById(1L));
        assertEquals(List.of(entity), controller.getAllEntreprises());
        controller.deleteEntreprise(1L);
        verify(service).deleteEntreprise(1L);
    }
}
