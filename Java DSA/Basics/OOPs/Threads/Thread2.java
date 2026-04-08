package OOPs.Threads;

public class Thread2 extends Thread
{
    Customers cc;
    Thread2(Customers c)
    {
        cc = c;
    }
    public void run()
    {
        cc.deposit(50000);
    }
}
