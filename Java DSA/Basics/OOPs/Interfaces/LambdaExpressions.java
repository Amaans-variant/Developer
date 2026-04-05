package OOPs.Interfaces;

interface IOoperations{
    int myOperations(int a);
}

public interface LambdaExpressions
{
    public static void main(String[] args) {
        IOoperations ref = a ->  a*a ;
        System.out.println(ref.myOperations(5));
    }
}
