package tn.esprit.backend.controller;

import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.controller.EntrepriseController;
import tn.esprit.backend.service.IEntrepriseService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseControllerTest {

    @Mock
    IEntrepriseService entrepriseService;

    @InjectMocks
    EntrepriseController controller;

    @Test
    void addEntreprise() {
        Entreprise entreprise = new Entreprise();
        when(entrepriseService.addEntreprise(entreprise)).thenReturn(entreprise);
        assertSame(entreprise, controller.addEntreprise(entreprise));
        verify(entrepriseService).addEntreprise(entreprise);
    }

    @Test
    void updateEntreprise() {
        Entreprise entreprise = new Entreprise();
        when(entrepriseService.updateEntreprise(entreprise)).thenReturn(entreprise);
        assertSame(entreprise, controller.updateEntreprise(entreprise));
        verify(entrepriseService).updateEntreprise(entreprise);
    }

    @Test
    void deleteEntreprise() {
        controller.deleteEntreprise(1L);
        verify(entrepriseService).deleteEntreprise(1L);
    }

    @Test
    void getEntrepriseById() {
        Entreprise entreprise = new Entreprise();
        when(entrepriseService.getEntrepriseById(1L)).thenReturn(entreprise);
        assertSame(entreprise, controller.getEntrepriseById(1L));
    }

    @Test
    void getAllEntreprises() {
        when(entrepriseService.getAllEntreprises()).thenReturn(List.of(new Entreprise()));
        assertEquals(1, controller.getAllEntreprises().size());
    }
}
