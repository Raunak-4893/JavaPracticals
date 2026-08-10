import java.util.Scanner;

public class charReplace {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        int i = sc.nextInt();
        char ch = sc.next().charAt(0);

        String r = s.substring(0, i) + ch + s.substring(i + 1);

        System.out.println(r);

        sc.close();
    }
}