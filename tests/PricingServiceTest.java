import data.SampleData;
import models.Part;
import services.PricingService;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PricingServiceTest {

    @Test
    void oldPriceRetrieval() {
        Part tyre = SampleData.getParts().get("tubeless_tyre");
        double oldPrice = PricingService.getPartPrice(tyre, LocalDate.of(2016, 6, 1));
        assertEquals(200, oldPrice);
    }

    @Test
    void newPriceRetrieval() {
        Part tyre = SampleData.getParts().get("tubeless_tyre");
        double newPrice = PricingService.getPartPrice(tyre, LocalDate.of(2016, 12, 15));
        assertEquals(230, newPrice);
    }

    @Test
    void totalCalculation() {
        Map<String, Part> data = SampleData.getParts();

        List<Part> selectedParts = Arrays.asList(
                data.get("steel_frame"),
                data.get("tubeless_tyre")
        );

        Map<String, Double> breakdown =
                PricingService.calculateBreakdown(selectedParts, LocalDate.of(2016, 12, 15));

        double total = breakdown.values().stream().mapToDouble(Double::doubleValue).sum();

        assertEquals(1430, total);
    }
}
