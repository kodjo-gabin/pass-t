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