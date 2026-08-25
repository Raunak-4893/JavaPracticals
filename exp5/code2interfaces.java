package exp5;
interface drawable {
    void draw();
}

interface printable {
    void print();
}

class inter implements drawable, printable {
    public void draw() {
        System.out.println("Drawing");
    }

    public void print() {
        System.out.println("Printing");
    }
}

public class code2interfaces {
    public static void main(String[] args) {
        inter i = new inter();
        i.draw();
        i.print();
    }
}