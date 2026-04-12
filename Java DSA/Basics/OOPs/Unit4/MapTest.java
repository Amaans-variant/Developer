package OOPs.Unit4;
import java.util.*;
public class MapTest
{
    public static void main(String[] args)
    {
        Map<String,String> hs = new HashMap<>();
        hs.put("Lucknow","Uttar Pradesh");
        hs.put("Raipur","Chattisgarh");
        hs.put("Bhopal","Madhya Pradesh");
        hs.put("Shimla","Himachal Pradesh");
        hs.put("Manali","Himachal Pradesh");
        hs.put("Nainital","Uttrakhand");
        System.out.println(hs);
        System.out.println();
        //For Traversing Map.
        Set set=hs.entrySet(); //Converting to set so that we can traverse
        Iterator itr = set.iterator();
        while(itr.hasNext())
        {
            //Converting to Map.Entry so that we can get key and value seperately.
            Map.Entry entry =(Map.Entry)itr.next();
            System.out.println(entry.getKey() +" " + entry.getValue());
        }
    }
}
