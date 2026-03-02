public class Account {
    private String accountHolderName ;
    private double balance;

    public  Account(String accountHolderName, double balance){
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }
    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }
    public void deposit(double amount){
        if (amount > 0){
            balance += amount;
            System.out.println("Deposit Successfully");
        }else {
            System.out.println("Invalid Amount");
        }
    }
    public void withdraw(double amount){
        if (amount > balance){
            System.out.println("Insufficient balance");
        }else if (amount > 0){
            balance -= amount;
            System.out.println("Withdraw Successfully");
        }else {
            System.out.println("Invalid Amount");
        }
    }

    @Override
    public String toString() {
        return "Name: " + accountHolderName + "| Balance: " + balance;
    }
}
