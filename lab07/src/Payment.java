
class PayPal extends Payment{
    @Override
    void processPayment() {
        System.out.println("Online payment Process");
    }
}
class DebitCard extends Payment{
    @Override
    void processPayment() {
        System.out.println("International card is used for payment process");
    }
}
class CreditCard extends Payment{
    @Override
    void processPayment() {
        System.out.println("Card will you  for payment process");
    }
}

public class Payment {

    void processPayment(){

    }
    public static void main(String[] args){
        Payment Dc = new DebitCard();  // dc stands for debit card object
        Payment Cc = new CreditCard();  // cc stands for credit card object
        Payment Pp = new PayPal();    // pp stands for PayPal object

        Dc.processPayment(); // calls debit card payment process payment method
        Cc.processPayment(); //  calls credit card payment process payment method
        Pp.processPayment();  // // calls PayPal payment process payment method
    }
}
