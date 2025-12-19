import java.io.IOException;

public class ThrowsExample
{
    static void readFile() throws IOException
    {
        throw new IOException("File Error");
    }
    public static void main(String[] args)
    {
        try
        {
            readFile();
        }catch(IOException e)
        {
            System.out.println("Exception Handled BY Caller ");
        }
    }
}

