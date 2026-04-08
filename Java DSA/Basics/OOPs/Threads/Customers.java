package OOPs.Threads;

public class Customers
{
    int amount = 0;
    synchronized void deposit(int amt)
    {
        System.out.println("Initial Amount : " + amount);
        amount = amount + amt;
        System.out.println("After Deposit: " + amount);
        notify();
    }
    synchronized void withdrawl(int amt)
    {
        try
        {
            wait();
        }
        catch(Exception ee)
        {

        }
        System.out.println("Initial Amount : " + amount);
        amount = amount -amt;
        System.out.println("After Withdrawl : " + amount);
    }
}
