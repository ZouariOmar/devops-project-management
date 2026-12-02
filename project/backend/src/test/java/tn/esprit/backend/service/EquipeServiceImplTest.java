package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.EquipeServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class EquipeServiceImplTest {

    private final EquipeRepository equipeRepository = mock(EquipeRepository.class);
    private final EntrepriseRepository entrepriseRepository = mock(EntrepriseRepository.class);
    private final ProjetRepository projetRepository = mock(ProjetRepository.class);
    private final EquipeServiceImpl service = new EquipeServiceImpl(equipeRepository, entrepriseRepository, projetRepository);

    @Test
    void addAndUpdateSaveTheEntity() {
        Equipe entity = new Equipe();
        when(equipeRepository.save(entity)).thenReturn(entity);

        assertSame(entity, service.addEquipe(entity));
        assertSame(entity, service.updateEquipe(entity));
    }

    @Test
    void readsAndDeletes() {
        Equipe entity = new Equipe();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(entity));
        when(equipeRepository.findAll()).thenReturn(List.of(entity));

        assertSame(entity, service.getEquipeById(1L));
        assertNull(service.getEquipeById(9L));
        assertEquals(List.of(entity), service.getAllEquipes());
        service.deleteEquipe(1L);
        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void findsTeamsOfACompany() {
        Equipe equipe = new Equipe();
        when(equipeRepository.findByEntrepriseId(2L)).thenReturn(List.of(equipe));

        assertEquals(List.of(equipe), service.getEquipesByEntreprise(2L));
    }

    @Test
    void assignsCompanyAndProject() {
        Equipe equipe = new Equipe();
        Entreprise entreprise = new Entreprise();
        Projet projet = new Projet();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(2L)).thenReturn(Optional.of(entreprise));
        when(projetRepository.findById(3L)).thenReturn(Optional.of(projet));

        service.assignEquipeToEntreprise(1L, 2L);
        service.assignEquipeToProjet(1L, 3L);

        assertSame(entreprise, equipe.getEntreprise());
        assertEquals(List.of(projet), equipe.getProjets());
        verify(equipeRepository, times(2)).save(equipe);
    }
}
