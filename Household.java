package Household_Module.Entity;

import java.util.ArrayList;

public class Household {

    private String householdID;
    private String address;
    private ArrayList<WaterFixture> fixtures;

    public Household(String householdID, String address) {
        setHouseholdID(householdID);
        setAddress(address);
        this.fixtures = new ArrayList<>();
    }

    public void setHouseholdID(String householdID) {
        if (householdID == null || householdID.trim().isEmpty()) {
            throw new IllegalArgumentException("Household ID cannot be empty.");
        }
        this.householdID = householdID;
    }

    public void setAddress(String address) {
        if (address == null || address.trim().isEmpty()) {
            throw new IllegalArgumentException("Address cannot be empty.");
        }
        this.address = address;
    }

    public String getHouseholdID() {
        return householdID;
    }

    public String getAddress() {
        return address;
    }

    public ArrayList<WaterFixture> getFixtures() {
        return new ArrayList<>(fixtures);
    }

    public void addFixture(WaterFixture fixture) {
        if (fixture == null) {
            throw new IllegalArgumentException("Fixture cannot be null.");
        }
        fixtures.add(fixture);
        System.out.println("Fixture added successfully!");
    }

    public double getTotalUsage() {
        double total = 0.0;
        for (WaterFixture f : fixtures) {
            total += f.calculateWaterUsage();
        }
        return total;
    }

    public void displayHouseholdDetails() {
        System.out.println("\n HOUSEHOLD DETAILS ");
        System.out.println("Household ID: " + householdID);
        System.out.println("Address: " + address);
        System.out.println("Number of Fixtures: " + fixtures.size());

        System.out.println("\n HOUSEHOLD FIXTURES ");
        if (fixtures.isEmpty()) {
            System.out.println("No fixtures added yet.");
        } else {
            for (WaterFixture f : fixtures) {
                f.displayDetails();
                System.out.println("--------------------------");
            }
        }

        System.out.println("Total Water Usage: " + getTotalUsage() + " litres");
    }
}
