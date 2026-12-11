package Household_Module.View;

import Household_Module.Entity.Household;
import java.util.ArrayList;
import java.util.Scanner;

public class HouseholdView {

    private Scanner scanner;

    public HouseholdView() {
        this.scanner = new Scanner(System.in);
    }

    public void showMenu() {
        System.out.println("\n HOUSEHOLD MANAGEMENT : ");
        System.out.println("1. Register Household");
        System.out.println("2. Search Household");
        System.out.println("3. View All Households");
        System.out.println("4. Add Water Fixture");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }

    public int getMenuChoice() {
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number.");
            scanner.nextLine();
            System.out.print("Enter your choice: ");
        }
        int choice = scanner.nextInt();
        scanner.nextLine();
        return choice;
    }

    public String getHouseholdID() {
        System.out.print("Enter Household ID: ");
        return scanner.nextLine().trim();
    }

    public String getAddress() {
        System.out.print("Enter Household Address: ");
        return scanner.nextLine().trim();
    }

    public String getFixtureID() {
        System.out.print("Enter Fixture ID: ");
        return scanner.nextLine().trim();
    }

    public String getFixtureName() {
        System.out.print("Enter Fixture Name: ");
        return scanner.nextLine().trim();
    }

    public double getFlowRate() {
        System.out.print("Enter Flow Rate (L/min): ");
        while (!scanner.hasNextDouble()) {
            System.out.println("Invalid input. Please enter a number.");
            scanner.nextLine();
            System.out.print("Enter Flow Rate (L/min): ");
        }
        double rate = scanner.nextDouble();
        scanner.nextLine();
        return rate;
    }

    public void displayHousehold(Household household) {
        if (household == null) {
            System.out.println("Household not found.");
            return;
        }
        household.displayHouseholdDetails();
    }

    public void displayAllHouseholds(ArrayList<Household> households) {
        if (households.isEmpty()) {
            System.out.println("No households registered.");
            return;
        }

        System.out.println("\n ALL HOUSEHOLDS : ");
        for (Household h : households) {
            h.displayHouseholdDetails();
        }
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
