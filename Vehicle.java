public abstract class Vehicle {
    protected String brand;
    protected int year;
    private Driver driver; // Composition: each Vehicle holds a reference to a Driver

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public Driver getDriver() {
        return driver;
    }


    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Vehicle: " + brand + " (" + year + ")");
    }

    public void displayAssignedDriver() {
        if (driver != null) {
            driver.displayDriverInfo();
        } else {
            System.out.println("Driver: No driver assigned.");
        }
    }
}
