package tn.esprit.autoloc.service.decorator;

import java.math.BigDecimal;

public class TvaDecorator extends PrixDecorator {

    public TvaDecorator(PrixLocation prixLocation) {
        super(prixLocation);
    }

    @Override
    public BigDecimal getTotal() {
        return super.getTotal().multiply(new BigDecimal("1.19"));
    }
}