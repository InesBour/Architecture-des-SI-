package tn.esprit.autoloc.service.decorator;

import java.math.BigDecimal;

public abstract class PrixDecorator implements PrixLocation {

    protected final PrixLocation prixLocation;

    protected PrixDecorator(PrixLocation prixLocation) {
        this.prixLocation = prixLocation;
    }

    @Override
    public BigDecimal getTotal() {
        return prixLocation.getTotal();
    }
}