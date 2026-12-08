package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/vehicule")
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    // GET http://localhost:8081/autoloc/vehicule/retrieve-all-vehicules
    @GetMapping("/retrieve-all-vehicules")
    public List<Vehicule> getVehicules() {
        return vehiculeService.listerVehicules();
    }

    // GET http://localhost:8081/autoloc/vehicule/retrieve-vehicule/1
    @GetMapping("/retrieve-vehicule/{vehicule-id}")
    public Vehicule retrieveVehicule(@PathVariable("vehicule-id") Long vehiculeId) {
        return vehiculeService.trouverVehicule(vehiculeId);
    }

    // POST http://localhost:8081/autoloc/vehicule/add-vehicule
    @PostMapping("/add-vehicule")
    public Vehicule addVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.ajouterVehicule(vehicule);
    }

    // PUT http://localhost:8081/autoloc/vehicule/modify-vehicule
    @PutMapping("/modify-vehicule")
    public Vehicule modifyVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.modifierVehicule(vehicule);
    }

    // DELETE http://localhost:8081/autoloc/vehicule/remove-vehicule/1
    @DeleteMapping("/remove-vehicule/{vehicule-id}")
    public void removeVehicule(@PathVariable("vehicule-id") Long vehiculeId) {
        vehiculeService.supprimerVehicule(vehiculeId);
    }

    @Operation(description = "Affecter un véhicule à une agence")
    @PutMapping("/assign-vehicule-to-agence/{vehicule-id}/{agence-id}")
    public Vehicule assignVehiculeToAgence(@PathVariable("vehicule-id") Long vehiculeId,
                                           @PathVariable("agence-id") Long agenceId) {
        return vehiculeService.affecterVehiculeAAgence(vehiculeId, agenceId);
    }

    @Operation(description = "Désaffecter un véhicule de son agence")
    @PutMapping("/unassign-vehicule-from-agence/{vehicule-id}")
    public void unassignVehiculeFromAgence(@PathVariable("vehicule-id") Long vehiculeId) {
        vehiculeService.desaffecterVehiculeDeAgence(vehiculeId);
    }

    @Operation(description = "Affecter un équipement à un véhicule")
    @PutMapping("/assign-equipement-to-vehicule/{vehicule-id}/{equipement-id}")
    public Vehicule assignEquipementToVehicule(@PathVariable("vehicule-id") Long vehiculeId,
                                               @PathVariable("equipement-id") Long equipementId) {
        return vehiculeService.affecterEquipementAVehicule(vehiculeId, equipementId);
    }

    @Operation(description = "Désaffecter un équipement d'un véhicule")
    @PutMapping("/unassign-equipement-from-vehicule/{vehicule-id}/{equipement-id}")
    public void unassignEquipementFromVehicule(@PathVariable("vehicule-id") Long vehiculeId,
                                               @PathVariable("equipement-id") Long equipementId) {
        vehiculeService.desaffecterEquipementDeVehicule(vehiculeId, equipementId);
    }
}