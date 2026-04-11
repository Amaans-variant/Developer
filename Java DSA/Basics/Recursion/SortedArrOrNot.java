package Recursion;

public class SortedArrOrNot
{
    public static void main(String[] args) {
        int[] arr = {2,3,7,5,6};
        int index = 0;
        boolean result = sorted(arr,index);
        System.out.println(result);

    }
    public static boolean sorted(int[] arr,int index) {
        if(arr.length - 1 == index)
        {
            return true;
        }
        return (arr[index] < arr[index + 1] && sorted(arr,index + 1));
    }
}

//// To show java is pass by value not pass by reference.
//public class SortedArrOrNot
//{
//public static void test(int[] a)
//{
//    a = new int[]{10, 20}; // Nayi chabi de di (New reference)
//}
//
//public static void main(String[] args)
//{
//    int[] myArr = {1, 2, 3};
//    test(myArr);
//    System.out.println(myArr[0]); // Output 1 hi aayega, 10 nahi!
//}
//}