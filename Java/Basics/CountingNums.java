public class CountingNums {
    public static void main(String[] args){
    int num = 122342322;
    int count = 0;
    while(num !=0){
        if(num%10==2){
            count++;
        }
        num = num/10;
    }
    System.out.println("No. of 2s in Digit: " +count);
}
}