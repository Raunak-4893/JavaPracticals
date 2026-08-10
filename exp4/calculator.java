package exp4;

import java.util.Scanner;

public class calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Integer a = Integer.valueOf(sc.next());
        Integer b = Integer.valueOf(sc.next());
        String op = sc.next();

        switch (op) {
            case "+": System.out.println(a + b); break;
            case "-": System.out.println(a - b); break;
            case "*": System.out.println(a * b); break;
            case "/": System.out.println(a / b); break;
            default: System.out.println("Invalid operator");
        }
        sc.close();
    }
}
