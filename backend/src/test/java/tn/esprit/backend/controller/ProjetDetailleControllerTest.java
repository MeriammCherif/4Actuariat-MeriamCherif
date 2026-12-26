package tn.esprit.backend.controller;

import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.controller.ProjetDetailleController;
import tn.esprit.backend.service.IProjetDetailleService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleControllerTest {

    @Mock
    IProjetDetailleService projetDetailleService;

    @InjectMocks
    ProjetDetailleController controller;

    @Test
    void addProjetDetaille() {
        ProjetDetaille projetDetaille = new ProjetDetaille();
        when(projetDetailleService.addProjetDetaille(projetDetaille)).thenReturn(projetDetaille);
        assertSame(projetDetaille, controller.addProjetDetaille(projetDetaille));
        verify(projetDetailleService).addProjetDetaille(projetDetaille);
    }

    @Test
    void updateProjetDetaille() {
        ProjetDetaille projetDetaille = new ProjetDetaille();
        when(projetDetailleService.updateProjetDetaille(projetDetaille)).thenReturn(projetDetaille);
        assertSame(projetDetaille, controller.updateProjetDetaille(projetDetaille));
        verify(projetDetailleService).updateProjetDetaille(projetDetaille);
    }

    @Test
    void deleteProjetDetaille() {
        controller.deleteProjetDetaille(1L);
        verify(projetDetailleService).deleteProjetDetaille(1L);
    }

    @Test
    void getProjetDetailleById() {
        ProjetDetaille projetDetaille = new ProjetDetaille();
        when(projetDetailleService.getProjetDetailleById(1L)).thenReturn(projetDetaille);
        assertSame(projetDetaille, controller.getProjetDetailleById(1L));
    }

    @Test
    void getAllProjetsDetailles() {
        when(projetDetailleService.getAllProjetsDetailles()).thenReturn(List.of(new ProjetDetaille()));
        assertEquals(1, controller.getAllProjetsDetailles().size());
    }

    @Test
    void getProjetDetaillesByProjet() {
        when(projetDetailleService.getProjetDetaillesByProjet(2L)).thenReturn(List.of(new ProjetDetaille()));
        assertEquals(1, controller.getProjetDetaillesByProjet(2L).size());
    }

    @Test
    void assignProjetDetailleToProjet() {
        ProjetDetaille detail = new ProjetDetaille();
        when(projetDetailleService.assignProjetDetailleToProjet(1L, 2L)).thenReturn(detail);
        assertSame(detail, controller.assignProjetDetailleToProjet(1L, 2L));
    }
}
