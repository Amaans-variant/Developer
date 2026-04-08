package OOPs.Threads;

public class MainThread
{
    public static void main(String[] args) {
        ThreadWorking t = new ThreadWorking();
        Thread t2 = new Thread(new Thread2());
        System.out.println("Starting 1st");
        t.start();
        System.out.println("Starting 2nd");
        t2.start();
        System.out.println("End of Main.");

    }
}
