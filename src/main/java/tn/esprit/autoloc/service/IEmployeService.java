package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Employe;
import java.util.List;

public interface IEmployeService {
    Employe ajouterEmploye(Employe employe);
    Employe modifierEmploye(Employe employe);
    List<Employe> listerEmployes();
    Employe trouverEmploye(Long id);
    void supprimerEmploye(Long id);

    Employe affecterEmployeAAgence(Long idEmploye, Long idAgence);
    void desaffecterEmployeDeAgence(Long idEmploye);
}