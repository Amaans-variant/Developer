package OOPs.Exceptions;

import java.util.Scanner;

public class RuntimeException
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {40,36,43,65,43};
        int i,d,ans;

        try {
            System.out.println("Enter the Index: ");
            i = sc.nextInt();
            System.out.println("Enter the divisor: ");
            d = sc.nextInt();
            ans = arr[i] / d;
            System.out.println(ans);
        }
        catch (Exception ee)
        {
            System.out.println("Some Error Occurred.");
        }
    }
}
