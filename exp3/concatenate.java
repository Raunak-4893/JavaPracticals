import java.util.Scanner;

public class concatenate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String first = sc.next();
        String last = sc.next();

        System.out.println(first + " " + last);

        sc.close();
    }
}