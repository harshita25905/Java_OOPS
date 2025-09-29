package hello;

class Student {
    String name;
    int roll;

    // Constructor with parameters
    Student(String name, int roll) {
        this.name = name;
        this.roll = roll;
    }

    // Copy constructor
    Student(Student s) {
        name = s.name;
        roll = s.roll;
    }

    void display() {
        System.out.println("Name: " + name + ", Roll: " + roll);
    }
}

public class StudentDemo {
    public static void main(String[] args) {
        Student s1 = new Student("Harshit", 1);
        Student s2 = new Student("krishna", 2);
        Student s3 = new Student(s1); // Using copy constructor

        s1.display();
        s2.display();
        s3.display();
    }
}
