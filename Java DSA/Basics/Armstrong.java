import java.util.Scanner;
public class Armstrong
 {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the Number: ");
        int input = in.nextInt();
        int originalNumber = input;
        int arm = 0;
        while(input != 0){
            int temp = input%10;
            arm += temp*temp*temp;
            input /=10;

        }
        if(arm==originalNumber){
            System.out.println("Given No. is Armstrong No.");
        }
        else{
            System.out.println("Not a Armstrong No.");
        }
    }
    
}
