package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Vehicule;

public interface IGestionVehicule {
    Vehicule ajouterVehicule(Vehicule vehicule);
    Vehicule modifierVehicule(Vehicule vehicule);
    void supprimerVehicule(Long id);
}