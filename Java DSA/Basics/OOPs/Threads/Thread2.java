package OOPs.Threads;

class Thread2 implements Runnable
{
    public void run()
    {
        for(int k = 1; k <= 10; k++)
        {
            System.out.println("K" + k);
        }
    }
}
