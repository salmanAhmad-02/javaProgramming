public class Driver {
    public static void main(String[] args) {
        BankAccount ex = new BankAccount("Suhail" , 5000);

        ex.deposit(10000);

        System.out.println(ex.getAccountHolder()+"\t"+ex.getBalance());
    }
}
