package single;

final class UPIPayment extends Payment{
    String upiId;

    void payViaUPI(String upiId, double amount){
        this.upiId = upiId;
        porcessPayment(amount);
        System.out.println("Paid ₹ "+amount+" successfully using UPI ID : "+upiId);
    }  
}
