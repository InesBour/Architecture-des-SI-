package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Vehicule;
import java.util.List;

public interface IConsultationVehicule {
    List<Vehicule> listerVehicules();
    Vehicule trouverVehicule(Long id);
}