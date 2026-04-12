package OOPs.Unit4;
import java.util.*;

public class HashSetTest
{
    public static void main(String[] args)
    {
        HashSet<String> hs = new HashSet<>();
        hs.add("First");
        hs.add("Second");
        hs.add("Third");
        hs.remove("Third");
        hs.add("Fourth");
        hs.add("Fifth");
        System.out.println(hs);

        System.out.println();
        for(String item: hs){
            System.out.println(item);
        }
        System.out.println();

        Iterator<String> itr = hs.iterator();
        while(itr.hasNext()){
            String st = itr.next();
            System.out.println(st);
        }

    }
}
