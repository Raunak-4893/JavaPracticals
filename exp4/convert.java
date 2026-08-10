package exp4;

public class convert {
    public static void main(String[] args) {
        int a = 10;
        Integer obj = Integer.valueOf(a);
        int b = obj.intValue();

        System.out.println("Primitive: " + a);
        System.out.println("Wrapper object: " + obj);
        System.out.println("Primitive from object: " + b);
    }
}
