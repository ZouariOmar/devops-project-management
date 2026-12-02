package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.ProjetDetailleServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ProjetDetailleServiceImplTest {

    private final ProjetDetailleRepository projetDetailleRepository = mock(ProjetDetailleRepository.class);
    private final ProjetRepository projetRepository = mock(ProjetRepository.class);
    private final ProjetDetailleServiceImpl service = new ProjetDetailleServiceImpl(projetDetailleRepository, projetRepository);

    @Test
    void addAndUpdateSaveTheEntity() {
        ProjetDetaille entity = new ProjetDetaille();
        when(projetDetailleRepository.save(entity)).thenReturn(entity);

        assertSame(entity, service.addProjetDetaille(entity));
        assertSame(entity, service.updateProjetDetaille(entity));
    }

    @Test
    void readsAndDeletes() {
        ProjetDetaille entity = new ProjetDetaille();
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(entity));
        when(projetDetailleRepository.findAll()).thenReturn(List.of(entity));

        assertSame(entity, service.getProjetDetailleById(1L));
        assertNull(service.getProjetDetailleById(9L));
        assertEquals(List.of(entity), service.getAllProjetsDetailles());
        service.deleteProjetDetaille(1L);
        verify(projetDetailleRepository).deleteById(1L);
    }

    @Test
    void findsDetailsOfAProject() {
        ProjetDetaille detail = new ProjetDetaille();
        when(projetDetailleRepository.findByProjetId(3L)).thenReturn(List.of(detail));

        assertEquals(List.of(detail), service.getProjetDetaillesByProjet(3L));
    }

    @Test
    void assignsProject() {
        ProjetDetaille detail = new ProjetDetaille();
        Projet projet = new Projet();
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(detail));
        when(projetRepository.findById(3L)).thenReturn(Optional.of(projet));

        service.assignProjetDetailleToProjet(1L, 3L);

        assertSame(projet, detail.getProjet());
        verify(projetDetailleRepository).save(detail);
    }
}
