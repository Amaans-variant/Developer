package OOPs.Threads;

public class MainStack
{
    public static void main(String[] args)
    {
        Shared s=new Shared();
        Thread01 t1=new Thread01(s);
        Thread02 t2=new Thread02(s);
        t1.start();
        t2.start();
    }
}
