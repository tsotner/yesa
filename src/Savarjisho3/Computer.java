package Savarjisho3;

public class Computer {
    String country;
    String brand;
    double price;
    boolean warranty;

    public Computer(String country, String brand, double price, boolean warranty) {
        this.country = country;
        this.brand = brand;
        this.price = price;
        this.warranty = warranty;
    }

    public void printInfo() {
        System.out.println("Computer: " + brand + " from " + country);
        System.out.println("Price: " + price + ", Warranty: " + warranty);
    }

    public class Monitor {
        double diagonal;
        String resolution;
        int hz;

        public Monitor(double diagonal, String resolution, int hz) {
            this.diagonal = diagonal;
            this.resolution = resolution;
            this.hz = hz;
        }

        public void printInfo() {
            System.out.println("Monitor: " + diagonal + " inch, " + resolution + ", " + hz + "Hz");
        }
    }

    public class Motherboard {
        int ramSlots;
        String ramType;
        int frequency;

        public Motherboard(int ramSlots, String ramType, int frequency) {
            this.ramSlots = ramSlots;
            this.ramType = ramType;
            this.frequency = frequency;
        }

        public void printInfo() {
            System.out.println("Motherboard: RAM slots " + ramSlots + ", type " + ramType + ", freq " + frequency);
        }
    }
}

