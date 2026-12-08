package tn.esprit.autoloc.service.tarification;

import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Vehicule;
import java.math.BigDecimal;
import java.math.RoundingMode;

@Component("CITADINE")
public class TarifCitadine implements TarifStrategy {
    @Override
    public BigDecimal calculerTarif(Vehicule vehicule, long nombreJours) {
        return vehicule.getTarifJournalier()
                .multiply(BigDecimal.valueOf(nombreJours))
                .setScale(2, RoundingMode.HALF_UP);
    }
}