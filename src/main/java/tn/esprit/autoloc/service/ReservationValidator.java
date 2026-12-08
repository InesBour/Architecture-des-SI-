package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import java.time.LocalDate;

@Service
public class ReservationValidator {

    public void validerPeriode(LocalDate dateDebut, LocalDate dateFin) {
        if (dateDebut == null || dateFin == null || dateFin.isBefore(dateDebut)) {
            throw new RuntimeException("Période de réservation invalide");
        }
    }
}