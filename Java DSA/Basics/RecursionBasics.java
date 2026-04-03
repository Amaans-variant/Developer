public class RecursionBasics
{
    public static void main(String[] args) {
        System.out.println(fun(5));
    }
//    static void fun(int n)
//    {
//        if(n == 0)
//        {
//            return;
//        }
//        fun(n-1);
//        System.out.println(n);
//    }
    // Factorial of a number.
    static int fun(int n)
    {
        if(n == 0)
        {
            return 1;
        }
        return n * fun(n -1);
    }
}
