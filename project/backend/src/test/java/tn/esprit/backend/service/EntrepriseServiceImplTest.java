package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.service.impl.EntrepriseServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class EntrepriseServiceImplTest {

    private final EntrepriseRepository entrepriseRepository = mock(EntrepriseRepository.class);
    private final EntrepriseServiceImpl service = new EntrepriseServiceImpl(entrepriseRepository);

    @Test
    void addAndUpdateSaveTheEntity() {
        Entreprise entity = new Entreprise();
        when(entrepriseRepository.save(entity)).thenReturn(entity);

        assertSame(entity, service.addEntreprise(entity));
        assertSame(entity, service.updateEntreprise(entity));
    }

    @Test
    void readsAndDeletes() {
        Entreprise entity = new Entreprise();
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(entity));
        when(entrepriseRepository.findAll()).thenReturn(List.of(entity));

        assertSame(entity, service.getEntrepriseById(1L));
        assertNull(service.getEntrepriseById(9L));
        assertEquals(List.of(entity), service.getAllEntreprises());
        service.deleteEntreprise(1L);
        verify(entrepriseRepository).deleteById(1L);
    }
}
