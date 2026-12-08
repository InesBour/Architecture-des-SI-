package tn.esprit.autoloc.service.observer;

import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Reservation;
import java.util.List;

@Component
public class ReservationNotifier {

    private final List<ReservationObserver> observers;

    public ReservationNotifier(List<ReservationObserver> observers) {
        this.observers = observers;
    }

    public void notifierObservers(Reservation reservation) {
        for (ReservationObserver observer : observers) {
            observer.update(reservation);
        }
    }
}