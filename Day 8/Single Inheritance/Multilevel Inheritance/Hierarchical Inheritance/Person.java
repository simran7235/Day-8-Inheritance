class Person {
    String name;
    int age;
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}
class Teacher extends Person {
    String subject;

    Teacher(String name, int age, String subject) {
        super(name, age);
        this.subject = subject;
    }

    void displayRole() {
        System.out.println("Role: Teacher");
        displayDetails();
        System.out.println("Subject: " + subject);
    }
}
class Student extends Person {
    String grade;

    Student(String name, int age, String grade) {
        super(name, age);
        this.grade = grade;
    }

    void displayRole() {
        System.out.println("Role: Student");
        displayDetails();
        System.out.println("Grade: " + grade);
    }
}
class Staff extends Person {
    String position;

    Staff(String name, int age, String position) {
        super(name, age);
        this.position = position;
    }

    void displayRole() {
        System.out.println("Role: Staff");
        displayDetails();
        System.out.println("Position: " + position);
    }
}
public class SchoolSystem {
    public static void main(String[] args) {
        Teacher t = new Teacher("Raghav", 35, "Mathematics");
        Student s = new Student("Simran", 20, "BCA 2nd Year");
        Staff st = new Staff("Swati", 40, "Librarian");
        System.out.println("----- Teacher Info -----");
        t.displayRole();

        System.out.println("\n----- Student Info -----");
        s.displayRole();

        System.out.println("\n----- Staff Info -----");
        st.displayRole();
    }
}
