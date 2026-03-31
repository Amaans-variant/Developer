public class NewtonRaphsonsqrt
{
    public static void main(String[] args)
    {
        int n = 50;
        double ans = sqrt(n);
        System.out.printf("%.3f", ans);
    }
    static double  sqrt(double n)
    {
        double x = n;
        double root;
        while(true) {
            root = 0.5 * (x + (n / x));
            if (Math.abs(root - x) < 0.5) {
                break;
            }
            x = root;
        }
        return root;
    }
}

