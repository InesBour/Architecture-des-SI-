package tn.esprit.autoloc.service.decorator;

import java.math.BigDecimal;

public class FraisLivraisonDecorator extends PrixDecorator {

    public FraisLivraisonDecorator(PrixLocation prixLocation) {
        super(prixLocation);
    }

    @Override
    public BigDecimal getTotal() {
        return super.getTotal().add(new BigDecimal("10.00"));
    }
}