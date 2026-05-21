package models;

import java.util.List;

public class Part {

    private String id;
    private String name;
    private String component;
    private List<PriceEntry> priceHistory;

    public Part(String id, String name, String component, List<PriceEntry> priceHistory) {
        this.id = id;
        this.name = name;
        this.component = component;
        this.priceHistory = priceHistory;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getComponent() {
        return component;
    }

    public List<PriceEntry> getPriceHistory() {
        return priceHistory;
    }
}
