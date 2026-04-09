package OOPs.Threads;

public class Thread02 extends Thread
{
    Shared ss;
    Thread02(Shared s)
    {
        ss=s;
    }
    public void run()
    {
        System.out.println("B1");
        System.out.println("B2");
        System.out.println("B3");
// Critical Section Start
        synchronized(ss)
        {
            System.out.print("[");
            System.out.print("x="+ss.x);
            ss.x=ss.x+2;
            System.out.print(" x="+ss.x);
            System.out.println("]");
        }
// Critical Section End
        System.out.println("B4");
        System.out.println("B5");
        System.out.println("B6");
    }
}
