package exception;

public class InsufficientBalanceException extends Exception{

    InsufficientBalanceException(String string){
        super(string);
    }
}
