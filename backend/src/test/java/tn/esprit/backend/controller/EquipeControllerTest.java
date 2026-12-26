package tn.esprit.backend.controller;

import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.controller.EquipeController;
import tn.esprit.backend.service.IEquipeService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeControllerTest {

    @Mock
    IEquipeService equipeService;

    @InjectMocks
    EquipeController controller;

    @Test
    void addEquipe() {
        Equipe equipe = new Equipe();
        when(equipeService.addEquipe(equipe)).thenReturn(equipe);
        assertSame(equipe, controller.addEquipe(equipe));
        verify(equipeService).addEquipe(equipe);
    }

    @Test
    void updateEquipe() {
        Equipe equipe = new Equipe();
        when(equipeService.updateEquipe(equipe)).thenReturn(equipe);
        assertSame(equipe, controller.updateEquipe(equipe));
        verify(equipeService).updateEquipe(equipe);
    }

    @Test
    void deleteEquipe() {
        controller.deleteEquipe(1L);
        verify(equipeService).deleteEquipe(1L);
    }

    @Test
    void getEquipeById() {
        Equipe equipe = new Equipe();
        when(equipeService.getEquipeById(1L)).thenReturn(equipe);
        assertSame(equipe, controller.getEquipeById(1L));
    }

    @Test
    void getAllEquipes() {
        when(equipeService.getAllEquipes()).thenReturn(List.of(new Equipe()));
        assertEquals(1, controller.getAllEquipes().size());
    }

    @Test
    void getEquipesByEntreprise() {
        when(equipeService.getEquipesByEntreprise(2L)).thenReturn(List.of(new Equipe()));
        assertEquals(1, controller.getEquipesByEntreprise(2L).size());
    }

    @Test
    void assignEquipeToEntreprise() {
        Equipe equipe = new Equipe();
        when(equipeService.assignEquipeToEntreprise(1L, 2L)).thenReturn(equipe);
        assertSame(equipe, controller.assignEquipeToEntreprise(1L, 2L));
    }

    @Test
    void assignEquipeToProjet() {
        Equipe equipe = new Equipe();
        when(equipeService.assignEquipeToProjet(1L, 2L)).thenReturn(equipe);
        assertSame(equipe, controller.assignEquipeToProjet(1L, 2L));
    }
}
