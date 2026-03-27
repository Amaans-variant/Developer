import java.util.Scanner;
public class StringPara {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the Name: ");
        String str = in.next();
        sukhvir(str);
    }
    static void sukhvir(String name){
        System.out.println("Hello!," + name);
    }
}
