import java.io.PrintWriter;
import java.io.IOException;
import java.io.FileWriter;
import java.util.Scanner;
static int nextId =1;
public static void main(String[] args){
    ArrayList<Account> accounts = new ArrayList<>();
    loadAccounts(accounts);
    Scanner scanner = new Scanner(System.in);
    boolean running= true;
    while (running){
        System.out.println("1 Create Account");
        System.out.println("2 Show All Account");
        System.out.println("3 Deposit Money");
        System.out.println("4 Withdraw Money");
        System.out.println("5 Show Total Bank Balance");
        System.out.println("6 Exit");
        System.out.println("7 Transfer Money");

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

    Account newAccount = new Account(nextId++,name,balance);
    accounts.add(newAccount);
    saveAccounts(accounts);
    System.out.println("Account Created Successfully");

}
public static void showAllAccount(ArrayList<Account> accounts){
    if(accounts.isEmpty()){
        System.out.println("No accounts available");
    }else {
        System.out.println("------ALL ACCOUNTS------");
        for (Account acc : accounts){
            System.out.println(acc);
        }
    }

}
public static void depositMoney(ArrayList<Account> accounts,Scanner scanner){
    System.out.println("Enter Account ID to deposit:");
    int id = Integer.parseInt(scanner.nextLine());

    //scanner.nextLine();
    //String name = scanner.nextLine();
    //for (Account a : accounts){
      //  if (a.getAccountHolderName().equalsIgnoreCase(name)){
    //    acc = a;

   Account acc = findAccountById(accounts,id);

    if (acc != null){
        System.out.println("Enter amount to deposit:");
        double amount = Double.parseDouble(scanner.nextLine());
        acc.deposit(amount);
    }else {
        System.out.println("Account not found!");
    }

}
public static void withdrawMoney(ArrayList<Account> accounts,Scanner scanner){
    System.out.println("Enter Account ID to Withdraw:");
    int id = Integer.parseInt(scanner.nextLine());

    // scanner.nextLine();
    //String name = scanner.nextLine();
    //    Account acc = null;
//    for (Account a:accounts){
//      if  (a.getAccountHolderName().equalsIgnoreCase(name)){
//          acc = a;
//          break;
//      }

    Account acc = findAccountById(accounts,id);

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

public static void saveAccounts(ArrayList<Account> accounts){
    try {
        PrintWriter writer = new PrintWriter(new FileWriter("accounts.txt",false));

        for (Account acc : accounts){
            writer.println(acc.getId() + "," + acc.getAccountHolderName() + "," + acc.getBalance());
        }
        writer.close();
        System.out.println("Account save Successfully!");
    }catch (IOException e){
        System.out.println("Error saving accounts :" + e.getMessage());
    }
}

public static void loadAccounts(ArrayList<Account> accounts){
    try {
        File file = new File("accounts.txt");
        if (!file.exists()) return;

        Scanner fileScanner = new Scanner(file);
        while (fileScanner.hasNextLine()){
            String line = fileScanner.nextLine();
            String[] parts = line.split(",");
            if (parts.length == 2){
                String name = parts[0];
                double balance = Double.parseDouble(parts[1]);
                accounts.add(new Account(nextId++,name,balance));
            }
        }
        fileScanner.close();

    } catch (FileNotFoundException e) {
        System.out.println("Error loading accounts: " + e.getMessage());
    }
}
public static Account findAccountById(ArrayList<Account> accounts, int id){
    for (Account a : accounts){
        if (a.getId()== id){
            return a;
        }
    }
    return null;
}