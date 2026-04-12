package OOPs.Unit4;
import java.util.*;
public class QueueExample
{
    public static void main(String[] args)
    {
        Queue<String> q = new LinkedList<>();
        q.add("First");
        q.add("Second");
        q.add("Third");
        q.add("Fourth");
        q.add("Fifth");
        q.add("Sixth");
        q.add("Seventh");
        System.out.println(q);
        System.out.println();
        q.remove();
        q.remove();
        System.out.println(q);
    }
}
