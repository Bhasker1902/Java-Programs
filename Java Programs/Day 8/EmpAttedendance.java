abstract class Employee {
    final int policyCode;
    String name;
    Employee(int code, String name) {
        policyCode = code;
        this.name = name;
    }
    void recordAttendance(int absentDays) {
        System.out.println("Absent Days: " + absentDays);
    }
    abstract void calculateDeduction(int absentDays);
    void generateReport() {
        System.out.println("Employee: " + name);
        System.out.println("Policy Code: " + policyCode);
    }
}
class PermanentEmployee extends Employee {
    PermanentEmployee(int code, String name) {
        super(code, name);
    }
    void calculateDeduction(int absentDays) {
        System.out.println("Deduction: " + (absentDays * 500));
    }
}
class ContractEmployee extends Employee {
    ContractEmployee(int code, String name) {
        super(code, name);
    }
    void calculateDeduction(int absentDays) {
        System.out.println("Deduction: " + (absentDays * 300));
    }
}
public class EmpAttendance {
    public static void main(String[] args) {
        Employee e1 = new PermanentEmployee(101, "Arun");
        e1.generateReport();
        e1.recordAttendance(2);
        e1.calculateDeduction(2);
        System.out.println();
        Employee e2 = new ContractEmployee(102, "Kumar");
        e2.generateReport();
        e2.recordAttendance(3);
        e2.calculateDeduction(3);
    }
}
