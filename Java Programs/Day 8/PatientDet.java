abstract class Patient {
    final int patientId;
    String name;
    Patient(int id, String name) {
        patientId = id;
        this.name = name;
    }
    abstract void calculateCharge();
    void display() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
    }
}
class Inpatient extends Patient {
    int days;
    double dailyCharge = 2000;
    Inpatient(int id, String name, int days) {
        super(id, name);
        this.days = days;
    }
    void calculateCharge() {
        System.out.println("Treatment Charge: " + (days * dailyCharge));
    }
}
class Outpatient extends Patient {
    double consultationFee = 500;
    Outpatient(int id, String name) {
        super(id, name);
    }
    void calculateCharge() {
        System.out.println("Treatment Charge: " + consultationFee);
    }
}
public class PatientDet {
    public static void main(String[] args) {
        Patient p1 = new Inpatient(101, "Arun", 3);
        p1.display();
        p1.calculateCharge();
        System.out.println();
        Patient p2 = new Outpatient(102, "Kumar");
        p2.display();
        p2.calculateCharge();
    }
}
