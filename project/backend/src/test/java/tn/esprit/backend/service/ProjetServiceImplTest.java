package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.ProjetServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ProjetServiceImplTest {

    private final ProjetRepository projetRepository = mock(ProjetRepository.class);
    private final ProjetServiceImpl service = new ProjetServiceImpl(projetRepository);

    @Test
    void addAndUpdateSaveTheEntity() {
        Projet entity = new Projet();
        when(projetRepository.save(entity)).thenReturn(entity);

        assertSame(entity, service.addProjet(entity));
        assertSame(entity, service.updateProjet(entity));
    }

    @Test
    void readsAndDeletes() {
        Projet entity = new Projet();
        when(projetRepository.findById(1L)).thenReturn(Optional.of(entity));
        when(projetRepository.findAll()).thenReturn(List.of(entity));

        assertSame(entity, service.getProjetById(1L));
        assertNull(service.getProjetById(9L));
        assertEquals(List.of(entity), service.getAllProjets());
        service.deleteProjet(1L);
        verify(projetRepository).deleteById(1L);
    }
}
