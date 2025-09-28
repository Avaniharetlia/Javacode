class Person {     protected String name;     protected int age;     protected String gender;     public Person(String name, int age, String gender) {         this.name = name; 
        this.age = age;         this.gender = gender; 
    } 
    public void displayDetails() { 
        System.out.println("Name: " + name); 
        System.out.println("Age: " + age); 
        System.out.println("Gender: " + gender); 
    } 
} 
class Student extends Person { 
    private String grade;     private int rollNumber;     public Student(String name, int age, String gender, String grade, int rollNumber) {         super(name, age, gender);         this.grade = grade;         this.rollNumber = rollNumber; 
    } 
    public void getGrade() { 
        System.out.println("Grade: " + grade); 
    } 
    public void displayDetails() {         super.displayDetails(); 
        System.out.println("Roll Number: " + rollNumber); 
        getGrade(); 
    } 
} 
class Teacher extends Person { 
    private String subject;     private double salary;     public Teacher(String name, int age, String gender, String subject, double salary) {         super(name, age, gender);         this.subject = subject;         this.salary = salary; 
    } 
    public void getSubject() { 
        System.out.println("Subject: " + subject); 
    } 
    @Override     public void displayDetails() {         super.displayDetails();         getSubject(); 
        System.out.println("Salary: " + salary); 
    } 
} 
class Staff extends Person {     private String department;     private String designation;     public Staff(String name, int age, String gender, String department, String designation) {         super(name, age, gender);         this.department = department;         this.designation = designation; 
    } 
    public void displayDetails() {         super.displayDetails(); 
        System.out.println("Department: " + department); 
        System.out.println("Designation: " + designation); 
    } 
} 
public class PersonTest {     public static void main(String[] args) { 
        Student s = new Student("Avani", 19, "Female", "A+", 101); 
        Teacher t = new Teacher("Dr. Mehta", 45, "Male", "Java Programming", 60000); 
        Staff st = new Staff("Kiran", 35, "Female", "Admin", "Clerk");         System.out.println("\n--- Student Details ---"); 
        s.displayDetails(); 
 
        System.out.println("\n--- Teacher Details ---"); 
        t.displayDetails(); 
 
        System.out.println("\n--- Staff Details ---");         st.displayDetails(); 
    } 
} 

