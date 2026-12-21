package com.passt.pass_t.service;

import com.passt.pass_t.exception.RegleMetierException;
import com.passt.pass_t.model.Depart;
import com.passt.pass_t.model.StatutDepart;
import com.passt.pass_t.model.Utilisateur;
import com.passt.pass_t.repository.DepartRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DepartServiceTest {

    @Mock
    private DepartRepository departRepository;

    @InjectMocks
    private DepartService departService;

    @Test
    void refuseUneCapaciteNulleOuNegative() {
        Utilisateur chauffeur = new Utilisateur();
        assertThrows(RegleMetierException.class, () ->
            departService.creerDepart(
                "Lomé -> Kara",
                LocalDate.now().plusDays(1),
                LocalTime.of(8, 0),
                new BigDecimal("5000"),
                0,
                chauffeur
            )
        );
        verify(departRepository, never()).save(any());
    }

    @Test
    void creeUnDepartPlanifieQuandCapaciteValide() {
        Utilisateur chauffeur = new Utilisateur();
        when(departRepository.save(any(Depart.class))).thenAnswer(inv -> inv.getArgument(0));

        Depart depart = departService.creerDepart(
            "Lomé -> Kara",
            LocalDate.now().plusDays(1),
            LocalTime.of(8, 0),
            new BigDecimal("5000"),
            40,
            chauffeur
        );

        assertEquals(StatutDepart.PLANIFIE, depart.getStatut());
        assertEquals(40, depart.getCapaciteMax());
        verify(departRepository).save(any(Depart.class));
    }
}
