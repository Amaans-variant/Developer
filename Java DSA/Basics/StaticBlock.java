public class StaticBlock
{
    static int a = 10;
    static int b;

    static
    {
        System.out.println("I am the static block.");
        b = a * 5;
    }
    public static void main(String[] args)
    {
        StaticBlock b = new StaticBlock();
        System.out.println(StaticBlock.b + " " + StaticBlock.a);
    }
}
