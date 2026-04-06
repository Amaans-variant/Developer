package OOPs.IOpackages;
import java.io.*;
public class ReadFile {
    public static void main(String[] args) {
        try {
            FileInputStream pj = new FileInputStream("/Users/macbookair/Developer/Java/ParentOne.java");
            int size = pj.available();
            byte[] data = new byte[size];
            pj.read(data);
            String str = new String(data);
            System.out.println(str);
            pj.close();
        }
        catch(Exception ee)
        {
            System.out.println(ee);
        }
    }
}
