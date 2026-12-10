package single;
class Payment{
    double amount;
    void porcessPayment(double amount){
        this.amount = amount;
        System.out.println("Initiating payment of ₹ "+ amount);
    }
}