package tn.esprit.autoloc.service.paiement;

import tn.esprit.autoloc.domain.Paiement;

public interface PaiementProcessor {
    void traiter(Paiement paiement);
}