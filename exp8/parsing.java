package exp8;
import java.util.*;

class parsing {
    static void convert(String s) {
        try {
            System.out.println(Integer.parseInt(s));
        } catch(NumberFormatException e) {
            System.out.println("Invalid number");
        }
    }

    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        convert(s.next());
    }
}
