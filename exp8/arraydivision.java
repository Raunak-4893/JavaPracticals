package exp8;

import java.util.*;

class arraydivision {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int[] a={10,20,30};
        int i=s.nextInt(), b=s.nextInt();

        try {
            System.out.println(a[i]/b);
        } catch(ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        } catch(ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid index");
        }
    }
}
