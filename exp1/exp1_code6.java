package exp1;

import java.util.*;

public class exp1_code6 {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int a=s.nextInt(),b=s.nextInt(),sum=0;

        for(int i=a;i<=b;i++)
            sum+=i;

        System.out.println(sum);
        s.close();
    }
}
