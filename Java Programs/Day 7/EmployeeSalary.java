class Employee {
    protected int employeeId;
    protected String employeeName;
    protected double basicSalary;
    Employee(int id, String name, double basicSalary) {
        this.employeeId = id;
        this.employeeName = name;
        this.basicSalary = basicSalary;
    }
    protected double calculateSalary() {
        return basicSalary;
    }
}
class PermanentEmployee extends Employee {
    PermanentEmployee(int id, String name, double basicSalary) {
        super(id, name, basicSalary);
    }
    protected double calculateSalary() {
        return basicSalary + (basicSalary * 0.20) + (basicSalary * 0.10);
    }
}
class ContractEmployee extends Employee {
    private int workingDays;
    private double dailyWage;
    ContractEmployee(int id, String name, int days, double wage) {
        super(id, name, 0);
        workingDays = days;
        dailyWage = wage;
    }
    protected double calculateSalary() {
        return workingDays * dailyWage;
    }
}
class Intern extends Employee {
    Intern(int id, String name) {
        super(id, name, 0);
    }
    protected double calculateSalary() {
        return 12000;
    }
}
public class EmployeeSalary {
    public static void main(String[] args) {
        Employee[] employees = {
            new PermanentEmployee(101, "Arun", 30000),
            new ContractEmployee(102, "Bala", 20, 800),
            new Intern(103, "Charan")
        };
        for (Employee e : employees) {
            System.out.println("Employee ID: " + e.employeeId);
            System.out.println("Name: " + e.employeeName);
            System.out.println("Salary: Rs. " + e.calculateSalary());
            System.out.println();
        }
    }
}
