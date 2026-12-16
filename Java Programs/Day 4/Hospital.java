class Staff {
    int id;
    String name;
    double salary;
    Staff(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    double calculateSalary() {
        return salary;
    }
    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }
}
class Doctor extends Staff {
    String specialization;
    double consultationFee;
    int patients;
    Doctor(int id, String name, double salary,
           String specialization, double fee, int patients) {
        super(id, name, salary);
        this.specialization = specialization;
        consultationFee = fee;
        this.patients = patients;
    }
    double calculateSalary() {
        return salary + (consultationFee * patients);
    }
    void display() {
        super.display();
        System.out.println("Role: Doctor");
        System.out.println("Specialization: " + specialization);
        System.out.println("Total Salary: " + calculateSalary());
    }
}
class Nurse extends Staff {
    String shift;
    String ward;
    double nightAllowance;
    Nurse(int id, String name, double salary,
          String shift, String ward, double allowance) {
        super(id, name, salary);
        this.shift = shift;
        this.ward = ward;
        nightAllowance = allowance;
    }
    double calculateSalary() {
        if (shift.equalsIgnoreCase("Night")) {
            return salary + nightAllowance;
        }
        return salary;
    }
    void display() {
        super.display();
        System.out.println("Role: Nurse");
        System.out.println("Shift: " + shift);
        System.out.println("Ward: " + ward);
        System.out.println("Total Salary: " + calculateSalary());
    }
}
class Technician extends Staff {
    String laboratory;
    int certifications;
    double bonusPerCertification;
    Technician(int id, String name, double salary,
               String lab, int certifications, double bonus) {
        super(id, name, salary);
        laboratory = lab;
        this.certifications = certifications;
        bonusPerCertification = bonus;
    }
    double calculateSalary() {
        return salary + (certifications * bonusPerCertification);
    }
    void display() {
        super.display();
        System.out.println("Role: Technician");
        System.out.println("Laboratory: " + laboratory);
        System.out.println("Certifications: " + certifications);
        System.out.println("Total Salary: " + calculateSalary());
    }
}
public class Hospital {
    public static void main(String[] args) {
        Staff[] staff = {
            new Doctor(101, "Arun", 50000,
                       "Cardiology", 500, 10),
            new Nurse(102, "Bala", 30000,
                      "Night", "ICU", 5000),
            new Technician(103, "Kumar", 25000,
                           "Laboratory", 3, 1000)
        };
        double totalPayroll = 0;
        for (Staff s : staff) {
            System.out.println("\nStaff Details:");
            s.display();
           totalPayroll += s.calculateSalary();
        }
        System.out.println("\nTotal Hospital Payroll: " + totalPayroll);
    }
}
