package OOPs.Exceptions;
import java.util.*;



class InvalidAgeException extends RuntimeException
{
       public String toString()
       {
           return "Enter the valid age in between 18 to 50.";
       }
}

public class Exception2
{
    public static void main(String[] args) throws Exception
    {
        Scanner sc = new Scanner(System.in);
        int age;
        System.out.println("Enter a valid age : ");
        age = sc.nextInt();
        if(age >50 || age < 18)
        {
            System.out.println("Invalid Age.");
            throw new InvalidAgeException();
        }
        System.out.println("A1");
        System.out.println("A2");
        System.out.println("A3");
    }
}
