package tn.esprit.autoloc.service.paiement;

import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Paiement;

@Component
public class CartePaiementProcessor implements PaiementProcessor {
    @Override
    public void traiter(Paiement paiement) {
        System.out.println("Paiement par CARTE : " + paiement.getMontant());
    }
}