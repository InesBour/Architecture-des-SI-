package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Vehicule;

public interface IGestionVehicule {
    Vehicule ajouterVehicule(Vehicule vehicule);
    Vehicule modifierVehicule(Vehicule vehicule);
    void supprimerVehicule(Long id);

    Vehicule affecterVehiculeAAgence(Long idVehicule, Long idAgence);
    void desaffecterVehiculeDeAgence(Long idVehicule);
    Vehicule affecterEquipementAVehicule(Long idVehicule, Long idEquipement);
    void desaffecterEquipementDeVehicule(Long idVehicule, Long idEquipement);
}