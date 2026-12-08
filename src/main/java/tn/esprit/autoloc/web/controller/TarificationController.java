package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.ITarificationService;
import tn.esprit.autoloc.service.IVehiculeService;
import java.math.BigDecimal;
import java.time.LocalDate;

@Tag(name = "Tarification")
@RestController
@AllArgsConstructor
@RequestMapping("/tarification")
public class TarificationController {

    private final IVehiculeService vehiculeService;
    private final ITarificationService tarificationService;

    @Operation(description = "Calculer le tarif d'une location selon la catégorie du véhicule")
    @GetMapping("/calculer")
    public BigDecimal calculer(
            @RequestParam("vehiculeId") Long vehiculeId,
            @RequestParam("dateDebut") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateDebut,
            @RequestParam("dateFin") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFin) {
        Vehicule vehicule = vehiculeService.trouverVehicule(vehiculeId);
        return tarificationService.calculerTarif(vehicule, dateDebut, dateFin);
    }
}