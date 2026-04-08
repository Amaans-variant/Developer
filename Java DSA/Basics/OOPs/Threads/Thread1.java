package OOPs.Threads;

public class Thread1 extends Thread
{
    Customers cc;
    Thread1(Customers c)
    {
        cc = c;
    }
    public void run()
    {
        cc.withdrawl(2500);
    }
}
