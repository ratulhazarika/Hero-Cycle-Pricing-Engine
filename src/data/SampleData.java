package data;

import models.Part;
import models.PriceEntry;

import java.time.LocalDate;
import java.util.*;

public class SampleData {

    public static Map<String, Part> getParts() {

        Map<String, Part> parts = new HashMap<>();

        parts.put("steel_frame",
                new Part(
                        "steel_frame",
                        "Steel Frame",
                        "Frame",
                        Arrays.asList(
                                new PriceEntry(
                                        LocalDate.of(2016,1,1),
                                        LocalDate.of(2016,11,30),
                                        1000
                                ),
                                new PriceEntry(
                                        LocalDate.of(2016,12,1),
                                        null,
                                        1200
                                )
                        )
                )
        );

        parts.put("tubeless_tyre",
                new Part(
                        "tubeless_tyre",
                        "Tubeless Tyre",
                        "Wheels",
                        Arrays.asList(
                                new PriceEntry(
                                        LocalDate.of(2016,1,1),
                                        LocalDate.of(2016,11,30),
                                        200
                                ),
                                new PriceEntry(
                                        LocalDate.of(2016,12,1),
                                        null,
                                        230
                                )
                        )
                )
        );

        return parts;
    }
}
