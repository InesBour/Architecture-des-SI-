package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.service.IReservationService;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/reservation")
public class ReservationController {

    private final IReservationService reservationService;

    @GetMapping("/retrieve-all-reservations")
    public List<Reservation> getReservations() {
        return reservationService.listerReservations();
    }

    @GetMapping("/retrieve-reservation/{reservation-id}")
    public Reservation retrieveReservation(@PathVariable("reservation-id") Long reservationId) {
        return reservationService.trouverReservation(reservationId);
    }

    @PostMapping("/add-reservation")
    public Reservation addReservation(@RequestBody Reservation reservation) {
        return reservationService.ajouterReservation(reservation);
    }

    @PutMapping("/modify-reservation")
    public Reservation modifyReservation(@RequestBody Reservation reservation) {
        return reservationService.modifierReservation(reservation);
    }

    @DeleteMapping("/remove-reservation/{reservation-id}")
    public void removeReservation(@PathVariable("reservation-id") Long reservationId) {
        reservationService.supprimerReservation(reservationId);
    }

    @Operation(description = "Affecter un contrat à une réservation")
    @PutMapping("/assign-contrat-to-reservation/{reservation-id}/{contrat-id}")
    public Reservation assignContratToReservation(@PathVariable("reservation-id") Long reservationId,
                                                  @PathVariable("contrat-id") Long contratId) {
        return reservationService.affecterContratAReservation(reservationId, contratId);
    }

    @Operation(description = "Désaffecter le contrat d'une réservation")
    @PutMapping("/unassign-contrat-from-reservation/{reservation-id}")
    public void unassignContratFromReservation(@PathVariable("reservation-id") Long reservationId) {
        reservationService.desaffecterContratDeReservation(reservationId);
    }
}