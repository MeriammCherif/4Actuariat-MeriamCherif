package tn.esprit.backend.controller;

import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.controller.ProjetController;
import tn.esprit.backend.service.IProjetService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetControllerTest {

    @Mock
    IProjetService projetService;

    @InjectMocks
    ProjetController controller;

    @Test
    void addProjet() {
        Projet projet = new Projet();
        when(projetService.addProjet(projet)).thenReturn(projet);
        assertSame(projet, controller.addProjet(projet));
        verify(projetService).addProjet(projet);
    }

    @Test
    void updateProjet() {
        Projet projet = new Projet();
        when(projetService.updateProjet(projet)).thenReturn(projet);
        assertSame(projet, controller.updateProjet(projet));
        verify(projetService).updateProjet(projet);
    }

    @Test
    void deleteProjet() {
        controller.deleteProjet(1L);
        verify(projetService).deleteProjet(1L);
    }

    @Test
    void getProjetById() {
        Projet projet = new Projet();
        when(projetService.getProjetById(1L)).thenReturn(projet);
        assertSame(projet, controller.getProjetById(1L));
    }

    @Test
    void getAllProjets() {
        when(projetService.getAllProjets()).thenReturn(List.of(new Projet()));
        assertEquals(1, controller.getAllProjets().size());
    }
}
