package exp2;
class Area {
    double r, l, b, s;

    Area() {
        r = 5;
        l = 6;
        b = 4;
        s = 5;
    }

    Area(double r, double l, double b, double s) {
        this.r = r;
        this.l = l;
        this.b = b;
        this.s = s;
    }

    Area(Area a) {
        r = a.r;
        l = a.l;
        b = a.b;
        s = a.s;
    }

    void display() {
        System.out.println("Circle = " + (3.14 * r * r));
        System.out.println("Rectangle = " + (l * b));
        System.out.println("Square = " + (s * s));
        System.out.println();
    }
}

public class code4 {
    public static void main(String[] args) {
        Area a1 = new Area();
        Area a2 = new Area(7, 8, 5, 6);
        Area a3 = new Area(a2);

        a1.display();
        a2.display();
        a3.display();
    }
}