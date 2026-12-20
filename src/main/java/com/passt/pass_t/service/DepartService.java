package com.passt.pass_t.service;

import com.passt.pass_t.exception.RegleMetierException;
import com.passt.pass_t.model.Depart;
import com.passt.pass_t.model.StatutDepart;
import com.passt.pass_t.model.Utilisateur;
import com.passt.pass_t.repository.DepartRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Service
public class DepartService {

    private final DepartRepository departRepository;

    public DepartService(DepartRepository departRepository) {
        this.departRepository = departRepository;
    }

    @Transactional
    public Depart creerDepart(String trajet, LocalDate date, LocalTime heure,
                              BigDecimal tarif, int capaciteMax, Utilisateur chauffeur) {
        if (capaciteMax <= 0) {
            throw new RegleMetierException("La capacité maximale doit être > 0 (RG02)");
        }
        Depart depart = new Depart();
        depart.setTrajet(trajet);
        depart.setDateDepart(date);
        depart.setHeureDepart(heure);
        depart.setTarifUnitaire(tarif);
        depart.setCapaciteMax(capaciteMax);
        depart.setStatut(StatutDepart.PLANIFIE);
        depart.setChauffeur(chauffeur);
        return departRepository.save(depart);
    }
}