package exp2;
class Mobile {
    String phone;
    double screen_size;

    Mobile(String phone, double screen_size) {
        this.phone = phone;
        this.screen_size = screen_size;
    }

    void display() {
        System.out.println("Phone: " + phone);
        System.out.println("Screen Size: " + screen_size + " inches");
        System.out.println();
    }
}

public class code2 {
    public static void main(String[] args) {

        Mobile m1 = new Mobile("Phone1", 6.8);
        Mobile m2 = new Mobile("Phone2", 6.1);
        Mobile m3 = new Mobile("Phone3", 6.3);
        Mobile m4 = new Mobile("Phone4", 6.7);
        Mobile m5 = new Mobile("Phone5", 6.7);

        m1.display();
        m2.display();
        m3.display();
        m4.display();
        m5.display();
    }
}