import java.util.Scanner;

public class toinputarr 
{ public static void main(String args[])
    {
        System.out.println("Hello");
        int[] arr =new int[20];
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<arr.length;i++)
        {
            arr[i]=sc.nextInt();
        }
    }
    
}
