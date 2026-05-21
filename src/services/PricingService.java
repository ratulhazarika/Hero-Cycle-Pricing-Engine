package services;

import models.Part;
import models.PriceEntry;

import java.time.LocalDate;
import java.util.*;

public class PricingService {

    public static double getPartPrice(Part part, LocalDate inputDate) {

        for (PriceEntry entry : part.getPriceHistory()) {

            boolean afterStart = !inputDate.isBefore(entry.getValidFrom());

            boolean beforeEnd = entry.getValidUntil() == null
                    || !inputDate.isAfter(entry.getValidUntil());

            if (afterStart && beforeEnd) {
                return entry.getPrice();
            }
        }

        return 0;
    }

    public static Map<String, Double> calculateBreakdown(
            List<Part> parts,
            LocalDate date
    ) {

        Map<String, Double> breakdown = new HashMap<>();

        for (Part part : parts) {

            double price = getPartPrice(part, date);

            breakdown.put(
                    part.getComponent(),
                    breakdown.getOrDefault(part.getComponent(), 0.0) + price
            );
        }

        return breakdown;
    }
}
