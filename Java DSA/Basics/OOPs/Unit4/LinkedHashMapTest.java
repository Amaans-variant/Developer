package OOPs.Unit4;
import java.util.*;


public class LinkedHashMapTest
{
    public static void main(String[] args)
    {
        Map<String,String> hs = new LinkedHashMap<>();
        hs.put("Lucknow","Uttar Pradesh");
        hs.put("Raipur","Chattisgarh");
        hs.put("Bhopal","Madhya Pradesh");
        hs.put("Shimla","Himachal Pradesh");
        hs.put("Manali","Himachal Pradesh");
        hs.put("Nainital","Uttrakhand");
        //Traverse Map/Elements can traverse in insertion order.
        for(Map.Entry<String,String> m:hs.entrySet()){
            System.out.println(m.getKey() +" " + m.getValue());
        }
    }
}
