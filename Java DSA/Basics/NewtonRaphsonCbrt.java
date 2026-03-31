public class NewtonRaphsonCbrt
{
    public static void main(String[] args) {
        int n = 27;
        System.out.printf("%.3f", cbrt(n));
    }
    static double cbrt(double n)
    {
        double x = n/3;
        double root;
        while(true)
        {
            root = 0.333333*(2*x +(n/(x*x)));
            if(Math.abs(root - x) < 0.00001){
                break;
            }
            x = root;
        }
        return root;
    }
}
