package com.worldcup.tickets.model;

public class TicketCategory {

    private Long id;
    private String name;        // Category 1, Category 2, Category 3, VIP
    private String description;
    private double price;
    private int availableSeats;
    private String zone;

    public TicketCategory() {}

    public TicketCategory(Long id, String name, String description, double price,
                          int availableSeats, String zone) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.availableSeats = availableSeats;
        this.zone = zone;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }

    public String getZone() { return zone; }
    public void setZone(String zone) { this.zone = zone; }

    public boolean isAvailable() {
        return availableSeats > 0;
    }
}
