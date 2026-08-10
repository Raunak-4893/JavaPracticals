package exp2;
class Student {
    String name;
    int roll;
    String dept;
    int marks;

    Student() {
        name = "ABC";
        roll = 1;
        dept = "CSE";
        marks = 80;
    }

    Student(String n, int r) {
        name = n;
        roll = r;
        dept = "CSE";
        marks = 90;
    }

    Student(Student s) {
        name = s.name;
        roll = s.roll;
        dept = s.dept;
        marks = s.marks;
    }

    void display() {
        System.out.println(name + " " + roll + " " + dept + " " + marks);
    }
}

public class code3 {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("Raunak", 2);
        Student s3 = new Student(s2);

        s1.display();
        s2.display();
        s3.display();
    }
}