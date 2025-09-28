class InsufficientFundsException extends Exception {     public InsufficientFundsException(String msg) { 
        super(msg); 
    } 
} 
class InvalidAmountException extends Exception {     public InvalidAmountException(String msg) {         super(msg); 
    } 
} 
class BankAccount {     private double balance;     public BankAccount(double initialBalance) { 
        balance = initialBalance; 
    } 
    public void deposit(double amount) throws InvalidAmountException { 
        if (amount <= 0) {             throw new InvalidAmountException("Deposit amount must be greater than zero."); 
        } 
        balance += amount; 
        System.out.println("Deposited: " + amount + ", Current Balance: " + balance); 
    } 
    public void withdraw(double amount) throws InsufficientFundsException, InvalidAmountException 
{ 
        if (amount <= 0) { 
            throw new InvalidAmountException("Withdrawal amount must be greater than zero."); 
        } 
        if (amount > balance) {             throw new InsufficientFundsException("Insufficient balance! Current balance: " + balance); 
        } 
        balance -= amount; 
        System.out.println("Withdrawn: " + amount + ", Remaining Balance: " + balance); 
    } 
} 
public class BankingApp {     public static void main(String[] args) { 
        BankAccount account = new BankAccount(1000); 
        try { 
            account.deposit(500);             account.withdraw(200);             account.withdraw(2000);  // throws InsufficientFundsException         } catch (InvalidAmountException | InsufficientFundsException e) { 
            System.out.println("Error: " + e.getMessage()); 
        } 
    } 
} 
