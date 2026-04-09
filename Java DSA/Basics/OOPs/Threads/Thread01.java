package OOPs.Threads;

public class Thread01 extends Thread
{
    Shared ss;
    Thread01(Shared s)
    {
        ss=s;
    }
    public void run() {
        System.out.println("A1");
        System.out.println("A2");
        System.out.println("A3");
// Critical Section Start
        synchronized (ss) {
            System.out.print("{");
            System.out.print("X=" + ss.x);
            ss.x = ss.x * 2;
            System.out.print(" X=" + ss.x);
            System.out.println("}");
        }
// Critical End
        System.out.println("A4");
        System.out.println("A5");
        System.out.println("A6");
    }
}
