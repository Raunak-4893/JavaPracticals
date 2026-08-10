package exp4;

import java.util.Scanner;

public class largest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Integer a = Integer.valueOf(sc.next());
        Integer b = Integer.valueOf(sc.next());
        Integer c = Integer.valueOf(sc.next());

        Integer large = a;
        if (b.compareTo(large) > 0) large = b;
        if (c.compareTo(large) > 0) large = c;

        System.out.println(large);
        sc.close();
    }
}
