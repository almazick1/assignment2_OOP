
public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota Camry", 2023, 4, "Hybrid");
        Motorcycle motorcycle = new Motorcycle("Harley-Davidson", 2021, true);
        Truck truck = new Truck("Volvo FH16", 2022, 25.5, 4);

        Driver driver1 = new Driver("Alexey Smirnov", "KZ-948271");
        Driver driver2 = new Driver("Elena Kim", "KZ-510394");

        car.setDriver(driver1);
        motorcycle.setDriver(driver1);
        truck.setDriver(driver2);

        Vehicle[] vehicles = {car, motorcycle, truck};

        System.out.println("=== Vehicle Management System Output ===\n");
        for (Vehicle vehicle : vehicles) {
            if (vehicle != null) {
                vehicle.startEngine();
                vehicle.displayInfo();
                vehicle.displayAssignedDriver();
                vehicle.stopEngine();
                System.out.println("----------------------------------------");
            }
        }
    }
}
