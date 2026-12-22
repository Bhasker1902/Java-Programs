abstract class Vehicle {
    final String registrationNumber;
    double rentalRate;
    Vehicle(String number, double rate) {
        registrationNumber = number;
        rentalRate = rate;
    }
    abstract void calculateRental(int days);
   void display() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Rental Rate: " + rentalRate);
    }
}
class Car extends Vehicle {
    Car(String number, double rate) {
        super(number, rate);
    }
    void calculateRental(int days) {
        System.out.println("Car Rental: " + (rentalRate * days));
    }
}
class Bike extends Vehicle {
    Bike(String number, double rate) {
        super(number, rate);
    }
    void calculateRental(int days) {
        System.out.println("Bike Rental: " + (rentalRate * days));
    }
}
public class BikeRent {
    public static void main(String[] args) {
        Vehicle v1 = new Car("TN38AB1234", 1500);
        v1.display();
        v1.calculateRental(3);
        System.out.println();
        Vehicle v2 = new Bike("TN38CD5678", 500);
        v2.display();
        v2.calculateRental(3);
    }
}
