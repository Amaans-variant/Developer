package OOPs.Unit4;
import java.util.Properties;
import java.io.*;

public class PropertiesExample
{
    public static void main(String[] args)
    {
        Properties p = new Properties();
        //Setting properties
        p.setProperty("database.url","database url details");
        p.setProperty("database.username","root");
        p.setProperty("database.password","password");
        //Saving properties to a file
        try(FileOutputStream f = new FileOutputStream("config.properties"))
        {
            p.store(f, "Database configuration");
            System.out.println("Properties saved successfully");
        }
        catch(Exception ee)
        {
            ee.printStackTrace();
        }
        //Loading properties from file
        Properties lp = new Properties();
        try(FileInputStream iif = new FileInputStream("config.properties"))
        {
            lp.load(iif);
            //Displaying the loaded properties
            System.out.println("Displaying loaded properties");
            lp.forEach((key,value) ->System.out.println(key + ":" + value));
            //Accessing specific property
            String dburl =lp.getProperty("database.url");
            System.out.println("Database Url" + dburl);
        }
        catch(Exception ee)
        {
            ee.printStackTrace();
        }
    }
}
