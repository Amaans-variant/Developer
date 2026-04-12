package OOPs.Unit4;
import java.util.*;
public class ComparatorTest
{
    public static void main(String[] args)
    {
        TreeSet<Products> st = new TreeSet<>();
        st.add(new Products(12,"Computer",35000));
        st.add(new Products(53,"CPU",6500));
        st.add(new Products(2,"HDD",2000));
        st.add(new Products(64,"Keyboard",500));
        st.add(new Products(26,"Mouse",300));
        st.add(new Products(673,"Monitor",3500));
        st.add(new Products(22,"Motherboard",6000));
        st.add(new Products(31,"Printer",12000));
        for(Products p:st)
        {
            System.out.println(p);
        }
    }
}
class Products implements Comparable
{
    int pcode;
    String name;
    int price;
    Products(int pcode, String name, int price)
    {
        this.pcode = pcode;
        this.name = name;
        this.price = price;
    }
    public String toString()
    {
        return pcode +":" +name + ":" +price;
    }
    public int compareTo(Object item)
    {
        Products p = (Products) item;
//        if(price>p.price)
//            return 1;
//        else if(price==p.price)
//            return 0;
//        else
//            return -1;
//        OR
//        return this.price - p.price;  // Ascending Order.
          return p.price - this.price;  // Descending Order.
    }
}
