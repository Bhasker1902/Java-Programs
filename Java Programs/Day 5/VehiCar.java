class Vehicle {
    String registrationNumber;
    String brand;
    double rentPerDay;
    Vehicle() {
        registrationNumber = "Not Assigned";
        brand = "Not Updated";
        rentPerDay = 0;
        System.out.println("Vehicle Constructor");
    }
    Vehicle(String reg, String brand, double rent) {
        this.registrationNumber = reg;
        this.brand = brand;
        this.rentPerDay = rent;
        System.out.println("Vehicle Constructor");
    }
}
class Car extends Vehicle {
    int seats;
    boolean ac;
    Car() {
        super();
        seats = 0;
        ac = false;
        System.out.println("Car Constructor");
    }
    Car(String reg, String brand, double rent,
        int seats, boolean ac) {
        super(reg, brand, rent);
        this.seats = seats;
        this.ac = ac;
        System.out.println("Car Constructor");
    }
    Car(Car obj) {
        this(obj.registrationNumber, obj.brand,
             obj.rentPerDay, obj.seats, obj.ac);
    }
    double calculateRent(int days) {
        double total = rentPerDay * days;
        if (ac) {
            total = total + (total * 10 / 100);
        }
        return total;
    }
    void display(int days) {
        System.out.println("Registration: " + registrationNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
        System.out.println("Total Rent: " + calculateRent(days));
    }
}
public class VehiCar {
    public static void main(String[] args) {
        System.out.println("Full Details:");
        Car c1 = new Car("TN01AB1234", "Toyota", 2000, 5, true);
        c1.display(3);
        System.out.println("\nPlaceholder:");
        Car c2 = new Car();
        System.out.println("\nCloned Car:");
        Car c3 = new Car(c1);
       c3.display(2);
    }
}