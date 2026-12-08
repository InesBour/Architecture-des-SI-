package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.repository.IContratRepository;
import tn.esprit.autoloc.repository.IReservationRepository;
import tn.esprit.autoloc.service.observer.ReservationNotifier;
import java.util.List;

@Service
public class ReservationServiceImpl implements IReservationService {

    private final IReservationRepository reservationRepository;
    private final IContratRepository contratRepository;
    private final ReservationValidator reservationValidator;
    private final ReservationNotifier reservationNotifier;

    public ReservationServiceImpl(IReservationRepository reservationRepository,
                                  IContratRepository contratRepository,
                                  ReservationValidator reservationValidator,
                                  ReservationNotifier reservationNotifier) {
        this.reservationRepository = reservationRepository;
        this.contratRepository = contratRepository;
        this.reservationValidator = reservationValidator;
        this.reservationNotifier = reservationNotifier;
    }

    @Override
    public Reservation ajouterReservation(Reservation reservation) {
        reservationValidator.validerPeriode(reservation.getDateDebut(), reservation.getDateFin());
        Reservation saved = reservationRepository.save(reservation);
        reservationNotifier.notifierObservers(saved);
        return saved;
    }

    @Override
    public Reservation modifierReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public List<Reservation> listerReservations() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation trouverReservation(Long id) {
        return reservationRepository.findById(id).orElse(null);
    }

    @Override
    public void supprimerReservation(Long id) {
        reservationRepository.deleteById(id);
    }

    @Override
    @Transactional
    public Reservation affecterContratAReservation(Long idReservation, Long idContrat) {
        Reservation reservation = reservationRepository.findById(idReservation).get();
        Contrat contrat = contratRepository.findById(idContrat).get();
        // Affecter le child (Contrat) au parent (Reservation, côté propriétaire)
        reservation.setContrat(contrat);
        return reservationRepository.save(reservation);
    }

    @Override
    @Transactional
    public void desaffecterContratDeReservation(Long idReservation) {
        Reservation reservation = reservationRepository.findById(idReservation).get();
        reservation.setContrat(null);
        reservationRepository.save(reservation);
    }
}