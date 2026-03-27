import java.util.Scanner;
public class Fibonacci {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the nth term: ");
        int input = in.nextInt();
        int a = 0;
        int b = 1;
        int i;
        for(i = 2; i <= input; i++){
            int temp = b;
            b = a + b;
            a = temp;
        }
        System.out.println("Nth Fibonacci Number: " +b);
    }
    
}
