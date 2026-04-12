package OOPs.Unit4;
import java.util.*;

public class StackTest
{
    public static void main(String[] args)
    {
        Stack<String> st = new Stack<>();
        st.push("Hi,");
        st.push("Samir");
        st.push("Bye");
        st.pop();
        st.push("Bye");
//        System.out.println(st);
        while(!st.isEmpty())
        {
            String o = st.pop();
            System.out.println(o);
        }
    }
}
