import java.util.Scanner;
public class ReversalString{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the Number: ");
        int input = in.nextInt();
            int reverse = 0;

        while(input != 0){
            int temp;
            temp = input%10;
            reverse = reverse*10 +temp;
            input = input/10;
          
        }
          System.out.println("Reverse is : " +reverse);
        
    }
}
