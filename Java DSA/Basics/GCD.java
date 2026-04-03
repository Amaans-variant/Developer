import java.util.Scanner;
    public class GCD
    {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter the Two Numbers : ");
            int a = sc.nextInt();
            int b = sc.nextInt();
            System.out.println("Greatest Common Factor is: " + gcd(a,b));
            System.out.println("Least Common Multiple : " + lcm(a,b));
        }
        static int gcd(int a, int b){
            if(b == 0) {
                return a;
            }
            else {
               return gcd(b, a % b);
            }
        }
        static int lcm(int a , int b)
        {
            return a*b/gcd(a,b);
        }
    }
