package Household_Module.Service;

import Household_Module.Entity.Household;
import Household_Module.Entity.WaterFixture;
import java.util.ArrayList;

public class HouseholdService {

    private ArrayList<Household> households;

    public HouseholdService() {
        this.households = new ArrayList<>();
    }

    public void registerHousehold(Household household) {
        if (household == null) {
            throw new IllegalArgumentException("Household cannot be null.");
        }
        if (findHouseholdByID(household.getHouseholdID()) != null) {
            throw new IllegalArgumentException("Household ID already exists.");
        }

        households.add(household);
        System.out.println("Household registered successfully!");
    }

    public Household findHouseholdByID(String householdID) {
        for (Household h : households) {
            if (h.getHouseholdID().equals(householdID)) {
                return h;
            }
        }
        return null;
    }

    public ArrayList<Household> getAllHouseholds() {
        return new ArrayList<>(households);
    }

    public void addFixtureToHousehold(String householdID, WaterFixture fixture) {
        Household target = findHouseholdByID(householdID);
        if (target == null) {
            throw new IllegalArgumentException("Household not found.");
        }
        target.addFixture(fixture);
    }

    public double getHouseholdTotalUsage(String householdID) {
        Household target = findHouseholdByID(householdID);
        if (target == null) {
            throw new IllegalArgumentException("Household not found.");
        }
        return target.getTotalUsage();
    }
}
