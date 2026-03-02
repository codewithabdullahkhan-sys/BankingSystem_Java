public static void main(String[] args){

    ArrayList<Account> accounts = new ArrayList<>();
    Scanner scanner = new Scanner(System.in);
    boolean running= true;
    while (running){
        System.out.println("1 Create Account");
        System.out.println("2 Show All Account");
        System.out.println("3 Deposit Money");
        System.out.println("4 Withdraw Money");
        System.out.println("5 Show Total Bank Balance");
        System.out.println("6 Exit");

        int choice = scanner.nextInt();
        switch (choice){
            case 1:
                createAccount(accounts,scanner);
                break;
            case 2:
                showAllAccount(accounts);
                break;
            case 3:
                depositMoney(accounts,scanner);
                break;
            case 4:
                withdrawMoney(accounts,scanner);
                break;
            case 5:
                showTotalBalance(accounts);
                break;
            case 6:
                running = false;
                break;
        }
    }
}
public static void createAccount(ArrayList<Account> accounts,Scanner scanner){
    System.out.println("Enter Account Holder Name ");
    scanner.nextLine();
    String name = scanner.nextLine();

    System.out.println("Enter Starting Balance");
    //scanner.nextInt();
   // double balance = scanner.nextDouble();
    double balance = Double.parseDouble(scanner.nextLine());

    Account newAccount = new Account(name,balance);
    accounts.add(newAccount);
    System.out.println("Account Created Successfully");

}
public static void showAllAccount(ArrayList<Account> accounts){
    if(accounts.isEmpty()){
        System.out.println("No accounts available");
    }else {
        for (Account acc : accounts){
            System.out.println(acc);
        }
    }

}
public static void depositMoney(ArrayList<Account> accounts,Scanner scanner){
    System.out.println("Enter Account Name to deposit:");
    scanner.nextLine();
    String name = scanner.nextLine();

    Account acc = null;
    for (Account a : accounts){
        if (a.getAccountHolderName().equalsIgnoreCase(name)){
            acc = a;
            break;
        }
    }
    if (acc != null){
        System.out.println("Enter amount to deposit:");
        double amount = Double.parseDouble(scanner.nextLine());
        acc.deposit(amount);
    }else {
        System.out.println("Account not found!");
    }

}
public static void withdrawMoney(ArrayList<Account> accounts,Scanner scanner){
    System.out.println("Enter Account Name to Withdraw:");
    scanner.nextLine();
    String name = scanner.nextLine();

    Account acc = null;
    for (Account a:accounts){
      if  (a.getAccountHolderName().equalsIgnoreCase(name)){
          acc = a;
          break;
      }
    }
    if (acc != null){
        System.out.println("Enter Amount to Withdraw:");
        double amount = Double.parseDouble(scanner.nextLine());
        acc.withdraw(amount);
    }else {
        System.out.println("Account Not found!:");
    }

}
public static void showTotalBalance(ArrayList<Account> accounts){
    double total = 0;
    for (Account acc : accounts){
        total += acc.getBalance();
    }
    System.out.println("Total Balance: " + total);
}