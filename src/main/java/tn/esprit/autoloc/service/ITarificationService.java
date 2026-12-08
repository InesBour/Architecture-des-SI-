package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Vehicule;
import java.math.BigDecimal;
import java.time.LocalDate;

public interface ITarificationService {
    BigDecimal calculerTarif(Vehicule vehicule, LocalDate dateDebut, LocalDate dateFin);
}