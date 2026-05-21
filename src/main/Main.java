package main;

import data.SampleData;
import models.Part;
import services.PricingService;

import java.time.LocalDate;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Map<String, Part> data = SampleData.getParts();

        List<Part> selectedParts = new ArrayList<>();

        selectedParts.add(data.get("steel_frame"));
        selectedParts.add(data.get("tubeless_tyre"));

        LocalDate date = LocalDate.of(2016,12,15);

        Map<String, Double> breakdown =
                PricingService.calculateBreakdown(selectedParts, date);

        double total = 0;

        System.out.println("Cycle Price Breakdown - " + date);
        System.out.println("-----------------------------------");

        for (String component : breakdown.keySet()) {

            double price = breakdown.get(component);

            total += price;

            System.out.println(component + " : ₹" + price);
        }

        System.out.println("-----------------------------------");
        System.out.println("TOTAL : ₹" + total);
    }
}
