package OOPs.Unit4;
import java.util.*;
public class TreeMapTest
{
    public static void main(String[] args)
    {
        Map<String,Integer> mp = new TreeMap<>();
        mp.put("Second",2);
        mp.put("Fourth",4);
        mp.put("Third",3);
        System.out.println("Map using tree map : " + mp);
        System.out.println();
        mp.put("Fifth",5);
        mp.put("Sixth",6);
        mp.put("Seventh",7);
        //Replace elements
        mp.replace("Fourth",44);
        System.out.println("After Replacement : " +mp);
        System.out.println();
        //Removing Element
        int rval = mp.remove("Sixth");
        System.out.println("Removed Value is " + rval);

    }
}
