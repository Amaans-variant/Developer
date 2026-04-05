package OOPs.Polymorphism;

public class Son extends Parent
{
    Son(int age)
    {
        super(age);
    }

    @Override
    public void career()
    {
        System.out.println("hi,");
    }

    @Override
    public void love()
    {
        System.out.println("bye");
    }

    @Override
    public String toString()
    {
        return "HI";
    }

}
