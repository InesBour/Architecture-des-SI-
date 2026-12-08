package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.tarification.TarifStrategy;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Map;

@Service
public class TarificationServiceImpl implements ITarificationService {

    private final Map<String, TarifStrategy> strategies;

    public TarificationServiceImpl(Map<String, TarifStrategy> strategies) {
        this.strategies = strategies;
    }

    @Override
    public BigDecimal calculerTarif(Vehicule vehicule, LocalDate dateDebut, LocalDate dateFin) {
        long nombreJours = Math.max(1, ChronoUnit.DAYS.between(dateDebut, dateFin));
        return strategies.get(vehicule.getCategorie().name())
                .calculerTarif(vehicule, nombreJours);
    }
}