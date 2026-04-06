package OOPs.IOpackages;

import java.io.FileInputStream;

public class IOBasics
{
    public static void main(String[] args) {
        try {
            FileInputStream pj = new FileInputStream("/Users/macbookair/Developer/Java/TestOne.java");
            int a1 = pj.read();
            int a2 = pj.read();
            int a3 = pj.read();
            pj.skip(1);
            byte[] b = new byte[8];
            pj.read(b);
            System.out.println(a1);
            System.out.println(a2);
            System.out.println(a3);
            System.out.println(b[0]);
            System.out.println(b[1]);
            System.out.println(b[2]);
            System.out.println(b[3]);
            int a4 = pj.available();
            System.out.println(a4);
            pj.close();
        }
        catch(Exception ee) {
            System.out.println(ee);
        }
    }
}
