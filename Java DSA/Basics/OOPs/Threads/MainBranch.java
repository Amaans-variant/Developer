package OOPs.Threads;

public class MainBranch
{
    public static void main(String[] args) {
        Customers c = new Customers();
        Thread1 t1 = new Thread1(c);
        Thread t2 = new Thread2(c);
        t1.start();
        t2.start();

    }
}
