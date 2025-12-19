package CustomException;

 class InvalidAgeException extends Exception
 {
     InvalidAgeException(String message)
     {
         super (message);
     }
 }
public class CustomCheckedException
{
    static void checkAge(int age) throws InvalidAgeException
    {
        if(age < 18)
        {
            throw new InvalidAgeException("Age must be 18 or Above");
        }
        System.out.println("Valid Age for Vote");
    }
    public static void main(String[] args)
    {
        try
        {
            checkAge(15);
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }

    }
}
