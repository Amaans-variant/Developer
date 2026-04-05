package OOPs.Polymorphism;

public class Daughter extends Parent
{
    public Daughter(int age)
    {
        super(age);
    }
    @Override
    public void career(){
        System.out.println("I love the age group : " + age);
    }
    public void love(){
        System.out.println("Hi");
    }
}
