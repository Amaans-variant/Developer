package OOPs.Polymorphism;

public class Main
{
    public static void main(String[] args) {
        Parent obj1 = new Daughter(3);
        Parent obj2 = new Son(4);

        System.out.println(obj2);
        obj2.career();
        obj1.love();
    }
}
