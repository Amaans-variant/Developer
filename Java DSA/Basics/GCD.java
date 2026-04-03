import java.util.Scanner;
    public class GCD
    {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter the Two Numbers : ");
            int a = sc.nextInt();
            int b = sc.nextInt();
            System.out.print("Greatest Common Factor is: " + gcd(a,b));
        }
        static int gcd(int a, int b){
            if(b == 0) {
                return a;
            }
            else {
               return gcd(b, a % b);
            }
        }
    }
