package Household_Module.Controller;

import Household_Module.Entity.Household;
import Household_Module.Entity.WaterFixture;
import Household_Module.Service.HouseholdService;
import Household_Module.View.HouseholdView;

public class HouseholdController {

    private HouseholdService service;
    private HouseholdView view;

    public HouseholdController() {
        this.service = new HouseholdService();
        this.view = new HouseholdView();
    }

    public void start() {
        boolean isRunning = true;

        while (isRunning) {
            view.showMenu();
            int choice = view.getMenuChoice();

            switch (choice) {
                case 1:
                    try {
                        String id = view.getHouseholdID();
                        String address = view.getAddress();

                        Household newHousehold = new Household(id, address);
                        service.registerHousehold(newHousehold);

                        view.displayMessage("Household registered successfully!");
                    } catch (IllegalArgumentException e) {
                        view.displayMessage(e.getMessage());
                    }
                    break;

                case 2:
                    try {
                        String id = view.getHouseholdID();
                        Household found = service.findHouseholdByID(id);

                        view.displayHousehold(found);
                    } catch (IllegalArgumentException e) {
                        view.displayMessage(e.getMessage());
                    }
                    break;

                case 3:
                    view.displayAllHouseholds(service.getAllHouseholds());
                    break;

                case 4:
                    try {
                        String householdId = view.getHouseholdID();
                        String fixtureId = view.getFixtureID();
                        String fixtureName = view.getFixtureName();
                        double flowRate = view.getFlowRate();

                        WaterFixture fixture = new WaterFixture(fixtureId, fixtureName, flowRate);
                        service.addFixtureToHousehold(householdId, fixture);

                        view.displayMessage("Water fixture added successfully!");
                    } catch (IllegalArgumentException e) {
                        view.displayMessage(e.getMessage());
                    }
                    break;

                case 5:
                    isRunning = false;
                    view.displayMessage("Exiting Household Management...");
                    break;

                default:
                    view.displayMessage("Invalid choice. Please try again.");
            }
        }
    }
}
