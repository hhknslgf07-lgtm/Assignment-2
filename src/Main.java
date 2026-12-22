
public class Main {

    public static void main(String[] args) {

        Driver driver1 = new Driver("John", "DL12345");
        Driver driver2 = new Driver("Michael", "DL67890");

        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Honda", 2023, false);
        Truck truck = new Truck("Volvo", 2021, 15.5, 6);

        car.setDriver(driver1);
        motorcycle.setDriver(driver2);
        truck.setDriver(driver1);

        Vehicle[] vehicles = {car, motorcycle, truck};

        for (Vehicle vehicle : vehicles) {
            System.out.println("\n--- Vehicle Information ---");

            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.displayDriverInfo();
            vehicle.stopEngine();
        }
    }
}
