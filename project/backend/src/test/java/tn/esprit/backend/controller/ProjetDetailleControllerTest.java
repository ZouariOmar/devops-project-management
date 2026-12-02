package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import java.time.LocalDate;
import tn.esprit.backend.dto.ProjetDetailleRequest;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class ProjetDetailleControllerTest {

    private final IProjetDetailleService service = mock(IProjetDetailleService.class);
    private final ProjetDetailleController controller = new ProjetDetailleController(service);

    @Test
    void addPassesRequestFieldsToService() {
        controller.addProjetDetaille(new ProjetDetailleRequest(1L, "CI", "Jenkins", 10.5, LocalDate.of(2026, 12, 2)));

        ArgumentCaptor<ProjetDetaille> captor = ArgumentCaptor.forClass(ProjetDetaille.class);
        verify(service).addProjetDetaille(captor.capture());
        ProjetDetaille entity = captor.getValue();
        assertEquals(1L, entity.getId());
        assertEquals("CI", entity.getDescription());
        assertEquals("Jenkins", entity.getTechnologie());
        assertEquals(10.5, entity.getCoutProvisoire());
        assertEquals(LocalDate.of(2026, 12, 2), entity.getDateDebut());
    }

    @Test
    void updatePassesRequestFieldsToService() {
        controller.updateProjetDetaille(new ProjetDetailleRequest(1L, "CI", "Jenkins", 10.5, LocalDate.of(2026, 12, 2)));

        ArgumentCaptor<ProjetDetaille> captor = ArgumentCaptor.forClass(ProjetDetaille.class);
        verify(service).updateProjetDetaille(captor.capture());
        ProjetDetaille entity = captor.getValue();
        assertEquals(1L, entity.getId());
        assertEquals("CI", entity.getDescription());
        assertEquals("Jenkins", entity.getTechnologie());
        assertEquals(10.5, entity.getCoutProvisoire());
        assertEquals(LocalDate.of(2026, 12, 2), entity.getDateDebut());
    }
}
