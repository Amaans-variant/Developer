public class BitManipulation {
    public static void main(String[] args)
    {
        int a = 10;
        int b = 20;
        System.out.println("Value of A " + a + " Value of B " + b);

        a ^=b;
        b = a^b;
        a = a^b;
        System.out.println("Value of A " + a + " Value of B " + b);

    }
}
