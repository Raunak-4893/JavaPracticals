package exp8;
import java.util.*;

class outofbounds {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int[] a={10,20,30,40,50};
        int i=s.nextInt();

        try {
            System.out.println(a[i]);
        } catch(ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid index");
        } finally {
            System.out.println("Access attempt completed");
        }
    }
}