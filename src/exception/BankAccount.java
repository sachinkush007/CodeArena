package exception;

public class BankAccount {

    private double balance = 5000;

    public void withdraw(double amount) {

        try {
            if (amount > balance) {
                throw new InsufficientBalanceException("Insufficient balance. Available: " + balance);
            }
            balance -= amount;
            System.out.println("Withdrawal successful! Remaining balance is: "+balance);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }


    }

    static void main() {

        BankAccount bankAccount = new BankAccount();
        bankAccount.withdraw(6000);

    }
}
