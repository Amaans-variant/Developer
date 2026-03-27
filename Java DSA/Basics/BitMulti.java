public class BitMulti {
    public static void main(String[] args) {
        // For Multiplication
//        int n = 10;
//        n = n << 2;     //     101000
//        System.out.println(n);

//        // For Odd or Even
//        int n = 7;
//        if((n & 1) == 0){
//            System.out.println("Even");
//        }
//        else{
//            System.out.println("Odd");
//        }

//        int n = 16;
//        int m = n - 1;
//        if ((n & m) != 0) {
//            System.out.println("No, " + n + " is not the power of Two");
//        } else {
//            System.out.println("Yes, It is power of Two");
//        }

//        // Bit Masking or Bit Flipper
//        int n = 10;
//        for (int i = 0; i < 4; i++) {
//            n = n ^ (1 << i);
//        }
//        System.out.println(n);

//        // Using bit finding the Powered value of a number.
//        int base  = 3;
//        int power = 6;
//        int ans   = 1;
//         while (power > 0) // jabtak power ki last bit zero nahi ho jati.
//         {
//            if((power & 1) == 1) // to check whether the given power's last is 1 or 0.
//            {
//                ans = ans * base; // if last bit is one then do this otherwise,
//            }
//            base = base * base;
//            power = power >> 1;
//         }
//        System.out.println(ans);

        // Set Bit problem to check no of set bits in a binary number i.e no. of 1s.
        int n = 4;
        int count = 0;
        for(int i = 0; i <= 4; i++)
        {
            if((n & 1) == 1)
            {
                count ++;
            }
                n = n >> 1;
        }
        System.out.println(count);
    }
}
