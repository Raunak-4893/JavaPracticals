package exp4;

import java.util.Scanner;

public class displayprivmitive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        Integer num = Integer.valueOf(s);

        System.out.println("Original string: " + s);
        System.out.println("Wrapper object: " + num);
        System.out.println("Primitive value: " + num.intValue());
        sc.close();
    }
}
