package exp1;

import java.util.*;

public class exp1_code5 {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt(),r=0,sum=0;

        while(n>0) {
            int d=n%10;
            r=r*10+d;
            sum+=d;
            n/=10;
        }

        System.out.println("Reverse="+r);
        System.out.println("Sum="+sum);
        s.close();
    }
}
