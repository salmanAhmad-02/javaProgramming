package single;

public class Checkout {
    public static void main(String[] args) {
        UPIPayment upi = new UPIPayment();
        upi.payViaUPI("mohan@okicici", 22000);
    }
}
