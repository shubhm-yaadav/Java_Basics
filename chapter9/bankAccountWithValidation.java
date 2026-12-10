// 
// ## Q1. Bank Account with Validation
// **Create:** class `Account` with `accNo`, `holderName`, `balance`.

// **What to do:**
// 1. Constructor sets all three fields.
// 2. `deposit(double amt)`: add only if `amt > 0`.
// 3. `withdraw(double amt)`: allow only if `amt > 0` and `amt <= balance`. Return `true` on success, `false` otherwise.
// 4. `transfer(Account to, double amt)`: withdraw from this account and deposit into `to`.
// 5. In `main`, make two accounts, transfer money, and print both balances.

// **Logic:** `transfer` should call `withdraw` first. Only if it returns `true` do you call `to.deposit(amt)`. That way money is never added without being taken.

class Account{
    int accNo;
    String holderName;
    int balance;

    public Account(){
        System.out.println("This is a non argument constructor");
    }
    public Account(int accNo, String name, int balance){
        this.accNo = accNo;
        this.holderName = name;
        this.balance = balance;     
    }

   //deposit method..........
    public void deposit(double amt){
        if (amt > 0){
            balance += amt;
        }
    }
    // withdrawl method............
    public boolean withdrawl(double amt){
        if (amt > 0 && amt <= balance ){
            balance -= amt;
            return true;
        }
        return false;
    }

    public boolean transfer(Account to, double amt){
        if (withdrawl(amt)) {
            to.deposit(amt);
            return true;
        }
        return false;
    }

}
public class bankAccountWithValidation {
    public static void main(String[] args) {
        Account ac = new Account(1, "shubham", 10);
        Account ac1 = new Account(2, "rohan", 20);
        
        ac.withdrawl(5);
        System.out.println(ac.balance);
        ac.deposit(10);
        System.out.println(ac.holderName +" has " +ac.balance);
        
        
    }
}
