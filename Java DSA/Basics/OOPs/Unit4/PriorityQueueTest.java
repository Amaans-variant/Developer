package OOPs.Unit4;
import java.util.*;
public class PriorityQueueTest
{
    public static void main(String[] args)
    {
        Queue<String> q = new PriorityQueue<>();
        q.add("First");
        q.add("Second");
        q.add("Third");
        q.add("Fourth");
        q.add("Fifth");
        q.add("Sixth");
        q.add("Seven");
        q.add("Eight");
        System.out.println(q);
        System.out.println();
//        q.remove();
        q.poll();
        System.out.println(q);
    }
}
