public class Account {
    private static int counter = 1;
    private int id;
    private String accountHolderName ;
    private double balance;

    public  Account(int id,String accountHolderName, double balance){
        this.id = id;
        this.id = counter++;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }
    public int getId(){
        return id;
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
        return "ID: " + id + " | Name: " + accountHolderName + "| Balance: " + balance;
    }
}
