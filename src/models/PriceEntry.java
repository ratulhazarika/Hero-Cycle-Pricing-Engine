package models;

import java.time.LocalDate;

public class PriceEntry {

    private LocalDate validFrom;
    private LocalDate validUntil;
    private double price;

    public PriceEntry(LocalDate validFrom, LocalDate validUntil, double price) {
        this.validFrom = validFrom;
        this.validUntil = validUntil;
        this.price = price;
    }

    public LocalDate getValidFrom() {
        return validFrom;
    }

    public LocalDate getValidUntil() {
        return validUntil;
    }

    public double getPrice() {
        return price;
    }
}
