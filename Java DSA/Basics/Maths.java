//public class Maths {
//    public static void main(String[] args)
//    {
//        int n = 15;
//        int i = 2;
//        while(i <= n)
//        {
//            if((n % i) == 0)
//            {
////                System.out.println("Not Prime");
//                break;
//            }
//            i++;
//        }
//        if(n == i){
//            System.out.println("Prime");
//        }
//        else
//        {
//            System.out.println("Not Prime");
//        }
//    }
//}
// The most Optimised way to the isPrime Problem.
public class Maths
{
    public static void main(String[] args)
    {
        int n = 101;
        if(isPrime(n))
        {
            System.out.println("Prime Number");
        }
        else
        {
            System.out.println("Not a Prime Number");
        }
    }
    public static boolean isPrime(int n)
    {
        if(n <= 1)
            return false;
        if(n <= 3)
            return false;
        if((n % 2) == 0 || (n % 3) == 0)
            return false;
        for(int i = 5; i * i <= n; i = i + 6)
        {
            if(n % i == 0 || n % (i + 2) == 0)
            {
                return false;
            }
        }
        return true;
    }
}
