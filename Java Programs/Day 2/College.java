class Institution {
    String name;
    String location;
    Institution(String name, String location) {
        this.name = name;
        this.location = location;
        System.out.println("Institution Constructor");
    }
    void display() {
        System.out.println("Institution: " + name);
        System.out.println("Location: " + location);
    }
    void close() {
        System.out.println("Institution Cleanup");
    }
}
class College extends Institution {
    String university;
    int departmentCount
    College(String name, String location,
            String university, int count) {
        super(name, location);
        this.university = university;
        departmentCount = count;
        System.out.println("College Constructor");
    }
    void display() {
        super.display();
        System.out.println("University: " + university);
        System.out.println("Department Count: " + departmentCount);
    }
    void close() {
        System.out.println("College Cleanup");
        super.close();
    }
}
class Department extends College implements AutoCloseable {
    String departmentName;
    String hod;
    Department(String name, String location,
               String university, int count,
               String departmentName, String hod) {
        super(name, location, university, count);
        this.departmentName = departmentName;
        this.hod = hod;
        System.out.println("Department Constructor");
    }
    void display() {
        super.display();
        System.out.println("Department: " + departmentName);
        System.out.println("HOD: " + hod);
    }
    public void close() {
        System.out.println("Department Cleanup");
        super.close();
    }
}
public class College {
    public static void main(String[] args) {
        try (Department d = new Department(
            "Hindusthan College",
            "Coimbatore",
            "Anna University",
            8,
            "Information Technology",
            "Dr. Kumar"
        ))){
            System.out.println("\nCollege Details:");
            d.display();
        }
    }
}
