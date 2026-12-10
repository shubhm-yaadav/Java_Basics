// Q4. Bank Account

// Create a parent class BankAccount with:
// - long accountNumber
// - String accountHolder
// - double balance
// Requirements:
// 1. Create a parameterized constructor.
// 2. Create a deposit() method.
// 3. Create a withdraw() method.
// Create a child class SavingsAccount with:

// - double interestRate

// Requirements:
// 1. Initialize parent properties using super().
// 2. Add a method calculateInterest().
// 3. Display account information.


class bankAccountt{
    long accountNumber;
    String accountHolder;
    double balance;

    public bankAccountt(long accountNumber, String accountHolder, double balance){
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount){
        balance += amount;
    }

    public void withdrawl(double amount){
        if (balance <= 0) {
            System.out.println("you don't have sufficent balance");
        } else{
            balance -= amount;
        } 
    }


}

class savingAcconunt extends bankAccountt{
    
    double intrestRate;

    savingAcconunt(long accountNumber, String accountHolder, double balance , double intrestRate){
        super(accountNumber, accountHolder, balance);
        this.intrestRate = intrestRate;
    }

    public double calculateInterest(){
        return (balance * intrestRate) / 100;
    }

    public void display(){
        System.out.println("Account number " + accountNumber);
        System.out.println("Account holder " + accountHolder);
    }
    
   
}
public class bankAccount {
public static void main(String[] args) {
    savingAcconunt s = new savingAcconunt(1, "shubham", 108379, 10);
    s.display();
}
}
