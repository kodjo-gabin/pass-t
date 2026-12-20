package com.passt.pass_t.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "depart")
public class Depart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String trajet;

    @Column(name = "date_depart", nullable = false)
    private LocalDate dateDepart;

    @Column(name = "heure_depart", nullable = false)
    private LocalTime heureDepart;

    @Column(name = "tarif_unitaire", nullable = false, precision = 10, scale = 2)
    private BigDecimal tarifUnitaire;

    @Column(name = "capacite_max", nullable = false)
    private int capaciteMax;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 15)
    private StatutDepart statut = StatutDepart.PLANIFIE;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "chauffeur_id", nullable = false)
    private Utilisateur chauffeur;

    public Long getId() { return id; }
    public String getTrajet() { return trajet; }
    public void setTrajet(String trajet) { this.trajet = trajet; }
    public LocalDate getDateDepart() { return dateDepart; }
    public void setDateDepart(LocalDate dateDepart) { this.dateDepart = dateDepart; }
    public LocalTime getHeureDepart() { return heureDepart; }
    public void setHeureDepart(LocalTime heureDepart) { this.heureDepart = heureDepart; }
    public BigDecimal getTarifUnitaire() { return tarifUnitaire; }
    public void setTarifUnitaire(BigDecimal tarifUnitaire) { this.tarifUnitaire = tarifUnitaire; }
    public int getCapaciteMax() { return capaciteMax; }
    public void setCapaciteMax(int capaciteMax) { this.capaciteMax = capaciteMax; }
    public StatutDepart getStatut() { return statut; }
    public void setStatut(StatutDepart statut) { this.statut = statut; }
    public Utilisateur getChauffeur() { return chauffeur; }
    public void setChauffeur(Utilisateur chauffeur) { this.chauffeur = chauffeur; }
}