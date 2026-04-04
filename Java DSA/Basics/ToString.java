import java.lang.String;
public class ToString
{
    static class Override
    {
        String name;

        Override(String name)
        {
            this.name = name;
         System.out.println("Method overriden");

        }
        @java.lang.Override
        public String toString() {
            return name;
        }
    }
    public static void main(String[] args)
    {
        Override n = new Override("Kunal");
        System.out.println(n);

    }

}
