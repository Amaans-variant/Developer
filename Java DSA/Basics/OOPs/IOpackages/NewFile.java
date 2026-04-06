package OOPs.IOpackages;
import java.io.*;

public class NewFile
{
    public static void main(String[] args) {
        try
        {
            FileOutputStream pj = new FileOutputStream("File.txt");
            pj.write(3);
            pj.write(34);
            pj.write(78);
            byte[] a = {23,5,64,64};
            pj.write(a);
            pj.write(a,1,2);
            pj.close();
            System.out.println("Done");
        }
        catch(Exception ee)
        {
            System.out.println(ee);
        }
    }
}
