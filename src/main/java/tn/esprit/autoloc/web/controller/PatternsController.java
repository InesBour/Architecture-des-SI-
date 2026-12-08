package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.context.ApplicationContext;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.ITarificationService;
import tn.esprit.autoloc.service.IVehiculeService;
import tn.esprit.autoloc.service.decorator.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

@Tag(name = "Design Patterns")
@RestController
@AllArgsConstructor
@RequestMapping("/patterns")
public class PatternsController {

    private final ApplicationContext context;
    private final IVehiculeService vehiculeService;
    private final ITarificationService tarificationService;

    @Operation(description = "Singleton : Spring fournit toujours la même instance du service")
    @GetMapping("/singleton")
    public String singleton() {
        IVehiculeService a = context.getBean(IVehiculeService.class);
        IVehiculeService b = context.getBean(IVehiculeService.class);
        return "Même instance : " + (a == b)
                + " | identique à celle injectée : " + (a == vehiculeService)
                + " | identité : " + System.identityHashCode(a);
    }

    @Operation(description = "Decorator : prix d'une location avec options (livraison, remise, TVA)")
    @GetMapping("/devis")
    public BigDecimal devis(
            @RequestParam("vehiculeId") Long vehiculeId,
            @RequestParam("dateDebut") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateDebut,
            @RequestParam("dateFin") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFin,
            @RequestParam(value = "livraison", defaultValue = "false") boolean livraison,
            @RequestParam(value = "remise", defaultValue = "false") boolean remise,
            @RequestParam(value = "tva", defaultValue = "false") boolean tva) {

        Vehicule vehicule = vehiculeService.trouverVehicule(vehiculeId);
        // Le prix de base vient de la stratégie de tarification (chapitre 7)
        PrixLocation prix = new PrixDeBase(tarificationService.calculerTarif(vehicule, dateDebut, dateFin));

        if (livraison) prix = new FraisLivraisonDecorator(prix);
        if (remise) prix = new RemiseDecorator(prix);
        if (tva) prix = new TvaDecorator(prix);

        return prix.getTotal().setScale(2, RoundingMode.HALF_UP);
    }
}