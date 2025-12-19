package CustomException;
class InsufficientBalance extends RuntimeException
{
    InsufficientBalance(String message)
    {
        super(message);
    }
}

public class CustomUncheckedException
{
    static void withdraw(double balance, double amount)
    {
        if(amount > balance)
        {
            throw new InsufficientBalance("Insufficient Balance");
        }
        System.out.println("Withdrawal successful");
    }

    public static void main(String[] args)
    {
        withdraw(5000, 7000);
    }

}
