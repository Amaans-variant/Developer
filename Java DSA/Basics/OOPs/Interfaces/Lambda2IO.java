package OOPs.Interfaces;


interface IOooperations
{
    String myOperation(int a, int b);
}

public interface Lambda2IO
{
    public static void main(String[] args) {
        IOooperations ref;
                ref = (a,b) -> {
            String str ="";
            if (a < b)
                str = a + " is less than " + b;
            else if (a > b)
                str = a + " is less than " + b;
            else
                str = a + "is equal to " + b;

             return str;
        };
        System.out.println(ref.myOperation(3,5));
        System.out.println(Math.sqrt(16));
    }
}
