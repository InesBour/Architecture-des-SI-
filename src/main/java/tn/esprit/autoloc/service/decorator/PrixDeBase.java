package tn.esprit.autoloc.service.decorator;

import java.math.BigDecimal;

public class PrixDeBase implements PrixLocation {

    private final BigDecimal prix;

    public PrixDeBase(BigDecimal prix) {
        this.prix = prix;
    }

    @Override
    public BigDecimal getTotal() {
        return prix;
    }
}