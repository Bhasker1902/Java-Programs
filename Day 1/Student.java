
class Student 
{
    private String rollNo = "720724110018";
    String name = "Bhasker";
    public double mark = 85.5;
    private void displayRollNo()
     {
        System.out.println("Roll Number: " + rollNo);
    }
    void displayName() 
    {
        System.out.println("Student Name: " + name);
    }
    public void displayMark() 
    {
        System.out.println("Student Mark: " + mark);
    }
    public static void main(String[] args) 
    {
        Student s = new Student();
        s.displayRollNo();
        s.displayName();
        s.displayMark();
    }
}

