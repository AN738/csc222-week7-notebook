public class PaymentDriver {

    public static void main(String[] args) {
        Payment p1 = new CreditCardPayment();
        PayPalPayment p2 = new PayPalPayment();
        p1.processPayment(29.99);
        p2.processPayment(42.50);
        p2.AuthorizationToken("E8rve3efe1");
    }//closes our main method/driver


}//closes our Payment Driver class
