package Household_Module.Entity;

public class WaterFixture {

    private String fixtureID;
    private String fixtureName;
    private double flowRate;

    public WaterFixture(String fixtureID, String fixtureName, double flowRate) {
        setFixtureID(fixtureID);
        setFixtureName(fixtureName);
        setFlowRate(flowRate);
    }

    public void setFixtureID(String fixtureID) {
        if (fixtureID == null || fixtureID.trim().isEmpty()) {
            throw new IllegalArgumentException("Fixture ID cannot be empty.");
        }
        this.fixtureID = fixtureID;
    }

    public void setFixtureName(String fixtureName) {
        if (fixtureName == null || fixtureName.trim().isEmpty()) {
            throw new IllegalArgumentException("Fixture name cannot be empty.");
        }
        this.fixtureName = fixtureName;
    }

    public void setFlowRate(double flowRate) {
        if (Double.isNaN(flowRate) || Double.isInfinite(flowRate) || flowRate <= 0) {
            System.out.println("Invalid flow rate. Set to 1.0 by default.");
            this.flowRate = 1.0;
            return;
        }
        this.flowRate = flowRate;
    }

    public String getFixtureID() {
        return fixtureID;
    }

    public String getFixtureName() {
        return fixtureName;
    }

    public double getFlowRate() {
        return flowRate;
    }

    public double calculateWaterUsage() {
        return 0.0;
    }

    public void displayDetails() {
        System.out.println("Fixture ID: " + fixtureID);
        System.out.println("Fixture Name: " + fixtureName);
        System.out.println("Flow Rate: " + flowRate + " L/min");
    }
}
