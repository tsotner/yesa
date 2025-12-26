import Savarjisho1.University;
import Savarjisho2.Car;
import Savarjisho3.Computer;
import Savarjisho5.Library;

public class Main {
    public static void main(String[] args) {
        University u = new University("Tbilisi State University", true, 12);
        u.printInfo();

        University.Student s = u.new Student("Nino", "Gogolashvili", 20, "1234567890", 91.5, 2);
        s.printInfo();

        Car[] cars = new Car[2];

        cars[0] = new Car("Toyota", "Corolla", "AA123BB");
        Car.Engine e1 = cars[0].new Engine("Gasoline", 4, 500000);

        cars[1] = new Car("BMW", "X5", "CC456DD");
        Car.Engine e2 = cars[1].new Engine("Diesel", 6, 700000);

        Car maxCar = cars[0];
        Car.Engine maxEngine = e1;
        if (e2.maxDistance > e1.maxDistance) {
            maxCar = cars[1];
            maxEngine = e2;
        }

        maxCar.printInfo();
        maxEngine.printInfo();

        Computer c = new Computer("USA", "Dell", 1200.0, true);
        c.printInfo();

        Computer.Monitor m = c.new Monitor(24, "1920x1080", 60);
        m.printInfo();

        Computer.Motherboard mb = c.new Motherboard(4, "DDR4", 3200);
        mb.printInfo();

        Library lib = new Library(1, "Central Library");
        lib.printInfo();

    }
}