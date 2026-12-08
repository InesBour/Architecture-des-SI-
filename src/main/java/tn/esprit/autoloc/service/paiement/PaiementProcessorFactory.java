package tn.esprit.autoloc.service.paiement;

import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.ModePaiement;

@Component
public class PaiementProcessorFactory {

    private final CartePaiementProcessor carte;
    private final EspecesPaiementProcessor especes;
    private final VirementPaiementProcessor virement;

    public PaiementProcessorFactory(CartePaiementProcessor carte,
                                    EspecesPaiementProcessor especes,
                                    VirementPaiementProcessor virement) {
        this.carte = carte;
        this.especes = especes;
        this.virement = virement;
    }

    public PaiementProcessor getProcessor(ModePaiement mode) {
        if (mode == null) {
            throw new IllegalArgumentException("Mode de paiement manquant");
        }
        return switch (mode) {
            case CARTE -> carte;
            case ESPECES -> especes;
            case VIREMENT -> virement;
        };
    }
}