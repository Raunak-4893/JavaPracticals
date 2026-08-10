package exp4;

import java.util.Scanner;

public class sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.next();
        String b = sc.next();

        Integer x = Integer.valueOf(a);
        Integer y = Integer.valueOf(b);

        System.out.println(x + y);
        sc.close();
    }
}
