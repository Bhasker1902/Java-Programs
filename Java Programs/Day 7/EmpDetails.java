abstract class Employee {
    final int empId;
    String name;
    Employee(int id, String n) {
        empId = id;
        name = n;
    }
    abstract double calculateSalary();
    void display() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + calculateSalary());
    }
}
class TeachingStaff extends Employee {
    TeachingStaff(int id, String n) {
        super(id, n);
    }
    double calculateSalary() {
        return 30000 + 5000;
    }
}
class AdministrativeStaff extends Employee {
    AdministrativeStaff(int id, String n) {
        super(id, n);
    }
    double calculateSalary() {
        return 20000 + 3000;
    }
}
public class EmpDetails {
    public static void main(String[] args) {
        TeachingStaff t = new TeachingStaff(101, "Arun");
        AdministrativeStaff a = new AdministrativeStaff(102, "Bala");
        t.display();
        a.display();
    }
}
