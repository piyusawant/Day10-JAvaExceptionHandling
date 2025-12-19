import java.io.FileReader;
import java.io.FileNotFoundException;

public class CheckedExceptionUsingTryCatch
{
    public static void main(String[] args)
    {
        try
        {
            FileReader fr = new FileReader("data.txt");
            System.out.println("File Opened SuccessFully..");
        }catch(FileNotFoundException e)
        {
            System.out.println("File not found!");
        }
    }
}
