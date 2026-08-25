package exp5;
interface sport {
    void play();
}

class student extends person implements sport {
    public void play() {
        System.out.println("Student plays sports");
    }
}

public class person {
    String name;
    int age;

    void walk() {
        System.out.println("Walking");
    }

    public static void main(String[] args) {
        student s = new student();
        s.name = "A";
        s.age = 20;
        s.walk();
        s.play();
    }
}