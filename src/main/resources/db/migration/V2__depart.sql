CREATE TABLE depart (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    trajet VARCHAR(150) NOT NULL,
    date_depart DATE NOT NULL,
    heure_depart TIME NOT NULL,
    tarif_unitaire NUMERIC(10, 2) NOT NULL CHECK (tarif_unitaire >= 0),
    capacite_max INT NOT NULL CHECK (capacite_max > 0),
    statut VARCHAR(15) NOT NULL DEFAULT 'PLANIFIE'
        CHECK (statut IN ('PLANIFIE', 'EN_COURS', 'TERMINE', 'ANNULE')),
    chauffeur_id BIGINT NOT NULL REFERENCES utilisateur(id)
<<<<<<< HEAD
);
=======
    );
>>>>>>> feature/US01-auth-roles
