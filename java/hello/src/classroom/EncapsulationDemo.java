package classroom;

class Student {
    private String name;
    private int roll;
    private int marks;

    Student(String name, int roll) {
        this.name = name;
        this.roll = roll;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        } else {
            System.out.println("Invalid marks");
        }
    }

    void display() {
        System.out.println("Name: " + name + ", Roll No: " + roll + ", Marks: " + marks);
    }
}

public class EncapsulationDemo {
    public static void main(String[] args) {
        Student s1 = new Student("Harshit", 100);

        s1.setMarks(87);
        s1.display();
        
        // s1.name = "Harshit"; // This would cause a compile error because name is private
    }
}
