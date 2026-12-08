package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.service.IEmployeService;
import java.util.List;

@Tag(name = "Gestion Employé")
@RestController
@AllArgsConstructor
@RequestMapping("/employe")
public class EmployeController {

    private final IEmployeService employeService;

    @Operation(description = "Récupérer tous les employés de la base de données")
    @GetMapping("/retrieve-all-employes")
    public List<Employe> getEmployes() {
        return employeService.listerEmployes();
    }

    @Operation(description = "Récupérer un employé par son identifiant")
    @GetMapping("/retrieve-employe/{employe-id}")
    public Employe retrieveEmploye(@PathVariable("employe-id") Long employeId) {
        return employeService.trouverEmploye(employeId);
    }

    @Operation(description = "Ajouter un employé")
    @PostMapping("/add-employe")
    public Employe addEmploye(@RequestBody Employe employe) {
        return employeService.ajouterEmploye(employe);
    }

    @Operation(description = "Modifier un employé")
    @PutMapping("/modify-employe")
    public Employe modifyEmploye(@RequestBody Employe employe) {
        return employeService.modifierEmploye(employe);
    }

    @Operation(description = "Supprimer un employé par son identifiant")
    @DeleteMapping("/remove-employe/{employe-id}")
    public void removeEmploye(@PathVariable("employe-id") Long employeId) {
        employeService.supprimerEmploye(employeId);
    }

    @Operation(description = "Affecter un employé à une agence")
    @PutMapping("/assign-employe-to-agence/{employe-id}/{agence-id}")
    public Employe assignEmployeToAgence(@PathVariable("employe-id") Long employeId,
                                         @PathVariable("agence-id") Long agenceId) {
        return employeService.affecterEmployeAAgence(employeId, agenceId);
    }

    @Operation(description = "Désaffecter un employé de son agence")
    @PutMapping("/unassign-employe-from-agence/{employe-id}")
    public void unassignEmployeFromAgence(@PathVariable("employe-id") Long employeId) {
        employeService.desaffecterEmployeDeAgence(employeId);
    }
}