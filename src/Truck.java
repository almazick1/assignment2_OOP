public class Truck extends Vehicle {
    private double capacity;
    private int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year); // Constructor chaining to Vehicle
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " Truck diesel engine started with a heavy rumble.");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " Truck diesel engine stopped.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Truck | Capacity: " + capacity + " tons | Axles: " + numAxles);
    }
}

