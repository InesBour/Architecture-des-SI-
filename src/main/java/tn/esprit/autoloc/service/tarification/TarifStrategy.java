package tn.esprit.autoloc.service.tarification;

import tn.esprit.autoloc.domain.Vehicule;
import java.math.BigDecimal;

public interface TarifStrategy {
    BigDecimal calculerTarif(Vehicule vehicule, long nombreJours);
}