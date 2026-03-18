package Encapsulation;

public class Main {

    public static void main(String[] args) {
        BankAccount account = new BankAccount();

        account.deposit(500);
        account.deposit(200);

        System.out.println("Balance: "+account.getBalance());
    }
    
}
