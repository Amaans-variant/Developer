package OOPs.Threads;

class ThreadM implements Runnable
{
    public void run()
    {
        for(int k = 1; k <= 10; k++)
        {
            System.out.println("K" + k);
        }
    }
}
