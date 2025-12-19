
public class ThrowExample
{
    static void checkAge(int age)
    {
        if(age < 18)
        {
            throw new ArithmeticException("Not Eligible for Vote ");
        }
        System.out.println("Eligible for Vote ");
    }
    public static void main(String[] args)
    {
        checkAge(22);
    }
}
