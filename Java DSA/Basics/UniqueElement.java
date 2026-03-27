public class UniqueElement {
    public static void main(String[] args) {
        int[] arr = {3,3,5,4,6,4,5,6,7};
        System.out.println(ans(arr));
    }
    public static int ans(int[] arr){
        int unique = 0;
        for(int n : arr){
             unique ^= n;
        }
        return unique;
    }
}
