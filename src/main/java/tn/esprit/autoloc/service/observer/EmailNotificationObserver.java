package tn.esprit.autoloc.service.observer;

import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Reservation;

@Component
public class EmailNotificationObserver implements ReservationObserver {
    @Override
    public void update(Reservation reservation) {
        System.out.println("Email : réservation n°" + reservation.getIdReservation()
                + " enregistrée du " + reservation.getDateDebut() + " au " + reservation.getDateFin());
    }
}