import java.util.Collections;
import java.util.Scanner;
import java.util.ArrayList;
public class Test01
{
    public static void main(String[] args)
    {
        Scanner n = new Scanner(System.in);

        System.out.print("Enter the Number: ");
        int i = n.nextInt();

        ArrayList<Integer> arr = new ArrayList<>();
        for (int j = 1; j*j <= i ; j++) {
            if((i % j) == 0)
            {
                arr.add(j);
            }
            if(i % j != j)
            {
                arr.add(i/j);
            }
        }
        Collections.sort(arr);

        if(arr.size() == 2)
        {
            System.out.println("It is a Prime Number.");
        }

        System.out.println("List of Factors the number: " + arr);

        double sum = 0;
        for (int k = 0; k < arr.size();k++)
        {
           sum = sum + arr.get(k);
        }

        double ans = sum/arr.size();
        System.out.println("Average of the Number's Factor : " + ans);
    }
}
