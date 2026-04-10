import java.util.Base64;

public class Base64Convert
{
    public static void main(String[] ar)
    {
    String str="Example of Base 64 Coversion";
    byte[] b=str.getBytes(); //Converting into Base64 (Encoding)
    String base64= Base64.getEncoder().encodeToString(b);
    System.out.println(base64); //Converting Base64 to Binary (Decoding)
    byte[] decodedBytes = Base64.getDecoder().decode(base64);
    String s=new String(decodedBytes);
        System.out.println(s);
    }
}
