package exp1;

import java.util.*;

public class exp1_code4 {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int a=s.nextInt(),b=s.nextInt();
        char op=s.next().charAt(0);

        switch(op) {
            case '+': System.out.println(a+b); break;
            case '-': System.out.println(a-b); break;
            case '*': System.out.println(a*b); break;
            case '/': System.out.println(a/b); break;
        }
        s.close();
    }
}