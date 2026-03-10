import java.util.Scanner;
public class Calculator {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int ans = 0;
        System.out.println("Enter the Numbers");
        int num1 = in.nextInt();
        int num2 = in.nextInt();
        System.out.println("Enter the operation that you to perform: ");
        char ch = in.next().trim().charAt(0);
        while(ch != 'x' || ch != 'X')
        {
            if(ch == '+'){
                ans = num1 + num2;
                 break;
            }
            if(ch == '-'){
                ans = num1 - num2;
                 break;
            }
            if(ch == '*'){
                ans = num1 * num2;
                 break;
            }
            if(ch == '/'){
                ans = num1 / num2;
                 break;
            }
            if(ch == '%'){
                ans = num1 % num2;
                 break;
            }
        }
        System.out.println("Your answer is: " +ans);
    }
    
}
