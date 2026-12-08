package tn.esprit.autoloc.service.decorator;

import java.math.BigDecimal;

public class RemiseDecorator extends PrixDecorator {

    public RemiseDecorator(PrixLocation prixLocation) {
        super(prixLocation);
    }

    @Override
    public BigDecimal getTotal() {
        return super.getTotal().multiply(new BigDecimal("0.90"));
    }
}