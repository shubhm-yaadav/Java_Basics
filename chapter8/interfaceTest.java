// Create an interface Payment with a method pay(double amount). Implement it in three classes: UpiPayment, CreditCardPayment and CashPayment. Create a Payment reference, assign different objects to it and call pay(). Explain what happens when the same reference calls different implementations.


interface payment{
     public void pay(double amount);
}

class upipayment implements payment{
    public void pay(double amount){
        System.out.println("you paid " +amount);
    }
}

  
public class interfaceTest {

    public static void main(String[] args) {
        
        payment payment = new upipayment();
        payment.pay(10);
    }
}
