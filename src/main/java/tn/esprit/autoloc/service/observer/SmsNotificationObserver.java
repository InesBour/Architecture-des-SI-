package tn.esprit.autoloc.service.observer;

import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Reservation;

@Component
public class SmsNotificationObserver implements ReservationObserver {
    @Override
    public void update(Reservation reservation) {
        System.out.println("SMS : réservation n°" + reservation.getIdReservation() + " confirmée");
    }
}