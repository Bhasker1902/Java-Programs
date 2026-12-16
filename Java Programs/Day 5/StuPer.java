class Person {
    String name;
    int age;
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}
class Student extends Person {
    int rollNumber;
    String department;
    Student(String name, int age, int roll, String dept) {
        super(name, age);
        rollNumber = roll;
        department = dept;
    }
    void display() {
        super.display();
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Department: " + department);
    }
}
class GraduateStudent extends Student {
    double cgpa;
    String thesisTitle;
    GraduateStudent(String name, int age, int roll,
                    String dept, double cgpa, String thesis) {
        super(name, age, roll, dept);
        this.cgpa = cgpa;
        thesisTitle = thesis;
    }
    String getResult() {
        if (cgpa >= 8.5) {
            return "Distinction";
        } else if (cgpa >= 7.0) {
            return "First Class";
        } else {
            return "Pass";
        }
    }
    void display() {
        super.display();
        System.out.println("CGPA: " + cgpa);
        System.out.println("Thesis: " + thesisTitle);
        System.out.println("Result: " + getResult());
    }
}
public class StuPer {
    public static void main(String[] args) {
        GraduateStudent s1 = new GraduateStudent(
            "Arun", 21, 101, "IT", 9.2, "Artificial Intelligence"
        );
        GraduateStudent s2 = new GraduateStudent(
            "Bala", 22, 102, "CSE", 7.5, "Cloud Computing"
        );
        GraduateStudent s3 = new GraduateStudent("Kumar", 23, 103, "ECE", 6.5, "IoT Technology");
        System.out.println("Student 1:");
        s1.display();
        System.out.println("\nStudent 2:");
        s2.display();
        System.out.println("\nStudent 3:");
        s3.display();
    }
}
