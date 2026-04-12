package OOPs.Unit4;
import java.util.*;

public class LinkedListTest
{
    public static void main(String[] args)
    {
        LinkedList<String> str = new LinkedList<>();
        str.add("Hello");
        str.add("Samir");
        str.add("Where");
        str.add("are");
        str.add(0,"Bye");
        str.remove(3);
//        System.out.println(str);
        for(int i = 0; i < str.size(); i++)
        {
            String s = str.get(i);
            System.out.println(s);
        }
        System.out.println();
        for(String item : str){
            System.out.println(item);
        }
        System.out.println();
        Iterator<String> itr = str.iterator();
        while(itr.hasNext())
        {
            String s1 = itr.next();
            System.out.println(s1);
        }
    }
}
