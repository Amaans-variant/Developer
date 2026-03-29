public class ListOfPrime
{
    public static void main(String[] args)
    {
        int n = 50;
        for (int i = 0; i <= n ; i++)
        {
            System.out.println(i + " " + issPrime(i));

        }
    }
    public static boolean issPrime(int n)
    {
       if(n <= 1)
           return false;
       for (int j = 2; j*j <= n ; j++)
            {
            if((n % j) == 0){
                return false;
            }
        }
        return true;
    }
}
