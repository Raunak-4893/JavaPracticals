package exp2;
class Cube {
    int length, breadth, height;

    Cube() {
        length = 2;
        breadth = 2;
        height = 2;
    }

    Cube(int l, int b, int h) {
        length = l;
        breadth = b;
        height = h;
    }

    Cube(Cube c) {
        length = c.length;
        breadth = c.breadth;
        height = c.height;
    }

    int volume() {
        return length * breadth * height;
    }
}

public class code1 {
    public static void main(String[] args) {

        Cube c1 = new Cube();

        Cube c2 = new Cube(4, 5, 6);

        Cube c3 = new Cube(c2);

        System.out.println("Cube 1 Vol = " + c1.volume());
        System.out.println("Cube 2 Vol = " + c2.volume());
        System.out.println("Cube 3 Vol = " + c3.volume());
    }
}