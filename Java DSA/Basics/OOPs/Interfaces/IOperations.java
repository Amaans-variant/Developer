package OOPs.Interfaces;

interface IOperations
{
    int myOperation(int a);
}
class MyOperations implements IOperations
{
    public int myOperation(int a)
    {
        return a*a;
    }
}
class MainClass
{
    public static void main(String[] args)
    {
        IOperations ref = new MyOperations();
        System.out.println(ref.myOperation(3));

    }
}
