package tn.esprit.autoloc.service.paiement;

import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Paiement;

@Component
public class VirementPaiementProcessor implements PaiementProcessor {
    @Override
    public void traiter(Paiement paiement) {
        System.out.println("Paiement par VIREMENT : " + paiement.getMontant());
    }
}