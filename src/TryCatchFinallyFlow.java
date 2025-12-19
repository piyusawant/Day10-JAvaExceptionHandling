public class TryCatchFinallyFlow
{
    public static void main(String[] args)
    {
        try
        {
            int[] arr = {10, 20, 30};
            System.out.println("Array Element: "+ arr[1]);
        }catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println("Invalid Index");
        }catch(Exception e)
        {
            System.out.println("General Exception");
        }finally
        {
            System.out.println("CleanUp Done");
        }
    }
}
