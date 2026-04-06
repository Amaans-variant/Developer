package OOPs.IOpackages;
import java.io.*;
import java.util.Scanner;
public class CopyFile {
    public static void main(String[] args) {
        try
        {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the Source File");
            String str = sc.nextLine();

            System.out.println("Enter the Destination File");
            String str2 = sc.nextLine();
            FileInputStream in = new FileInputStream(str);
            int size = in.available();
            byte[] data = new byte[size];
            in.read(data);
            in.close();

            FileOutputStream out = new FileOutputStream(str2);
            out.write(data);
            out.close();
            System.out.println("Done");
        }
        catch(Exception ee)
        {
            System.out.println(ee);
        }
    }
}
