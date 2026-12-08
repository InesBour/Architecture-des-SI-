package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.repository.IPaiementRepository;
import tn.esprit.autoloc.service.paiement.PaiementProcessorFactory;
import java.util.List;

@Service
public class PaiementServiceImpl implements IPaiementService {

    private final IPaiementRepository paiementRepository;
    private final PaiementProcessorFactory paiementProcessorFactory;

    public PaiementServiceImpl(IPaiementRepository paiementRepository,
                               PaiementProcessorFactory paiementProcessorFactory) {
        this.paiementRepository = paiementRepository;
        this.paiementProcessorFactory = paiementProcessorFactory;
    }

    @Override
    public Paiement ajouterPaiement(Paiement paiement) {
        paiementProcessorFactory.getProcessor(paiement.getModePaiement()).traiter(paiement);
        return paiementRepository.save(paiement);
    }

    @Override
    public Paiement modifierPaiement(Paiement paiement) {
        return paiementRepository.save(paiement);
    }

    @Override
    public List<Paiement> listerPaiements() {
        return paiementRepository.findAll();
    }

    @Override
    public Paiement trouverPaiement(Long id) {
        return paiementRepository.findById(id).orElse(null);
    }

    @Override
    public void supprimerPaiement(Long id) {
        paiementRepository.deleteById(id);
    }
}