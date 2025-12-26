package Savarjisho2;

public class Car {
    String company;
    String model;
    String plateNumber;

    public Car(String company, String model, String plateNumber) {
        this.company = company;
        this.model = model;
        this.plateNumber = plateNumber;
    }

    public class Engine {
        String fuelType;
        int cylinders;
        public int maxDistance;

        public Engine(String fuelType, int cylinders, int maxDistance) {
            this.fuelType = fuelType;
            this.cylinders = cylinders;
            this.maxDistance = maxDistance;
        }

        public void printInfo() {
            System.out.println("Engine: " + fuelType + ", cylinders: " + cylinders + ", max distance: " + maxDistance);
        }
    }

    public void printInfo() {
        System.out.println("Car: " + company + " " + model + ", plate: " + plateNumber);
    }
}
