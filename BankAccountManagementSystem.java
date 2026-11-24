import java.util.Scanner;

// 1. ENCAPSULATION - Base Class
class BankAccount {
    private String accountHolderName;
    private long accountNumber;
    private double balance;

    // CONSTRUCTOR
    public BankAccount(String accountHolderName, long accountNumber, double initialBalance) {
        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
        // VALIDATION: Initial balance should not be negative
        if (initialBalance < 0) {
            System.out.println("Initial balance cannot be negative. Setting balance to 0.");
            this.balance = 0;
        } else {
            this.balance = initialBalance;
        }
    }

    // Getters - Encapsulation
    public String getAccountHolderName() { return accountHolderName; }
    public long getAccountNumber() { return accountNumber; }
    public double getBalance() { return balance; }

    protected void setBalance(double balance) { this.balance = balance; }

    // 2. DEPOSIT MONEY
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Error: Deposit amount must be greater than 0!");
            return;
        }
        balance += amount;
        System.out.println("Rs. " + amount + " Deposit Successful! New Balance: Rs. " + balance);
    }

    // 3. WITHDRAW MONEY - Base method for Polymorphism
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Error: Withdraw amount must be greater than 0!");
        } else if (amount > balance) {
            System.out.println("Error: Insufficient Balance! Your Balance: Rs. " + balance);
        } else {
            balance -= amount;
            System.out.println("Rs. " + amount + " Withdraw Successful! Remaining Balance: Rs. " + balance);
        }
    }

    // 4. DISPLAY ACCOUNT DETAILS
    public void displayAccountDetails() {
        System.out.println("\n----- Account Details -----");
        System.out.println("Holder Name   : " + accountHolderName);
        System.out.println("Account No    : " + accountNumber);
        System.out.println("Account Type  : General");
        System.out.println("Balance       : Rs. " + balance);
        System.out.println("---------------------------");
    }

    // 5. CHECK BALANCE
    public void checkBalance() {
        System.out.println("Current Available Balance: Rs. " + balance);
    }
}

// INHERITANCE - Savings Account
class SavingsAccount extends BankAccount {
    public SavingsAccount(String name, long accNo, double bal) {
        super(name, accNo, bal);
    }

    // POLYMORPHISM - Method Overriding
    @Override
    public void displayAccountDetails() {
        System.out.println("\n----- Account Details -----");
        System.out.println("Holder Name   : " + getAccountHolderName());
        System.out.println("Account No    : " + getAccountNumber());
        System.out.println("Account Type  : Savings Account");
        System.out.println("Balance       : Rs. " + getBalance());
        System.out.println("---------------------------");
    }
}

// INHERITANCE - Current Account
class CurrentAccount extends BankAccount {
    public CurrentAccount(String name, long accNo, double bal) {
        super(name, accNo, bal);
    }

    @Override
    public void displayAccountDetails() {
        System.out.println("\n----- Account Details -----");
        System.out.println("Holder Name   : " + getAccountHolderName());
        System.out.println("Account No    : " + getAccountNumber());
        System.out.println("Account Type  : Current Account");
        System.out.println("Balance       : Rs. " + getBalance());
        System.out.println("---------------------------");
    }
}

// MAIN CLASS
public class BankAccountManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount account = null;

        System.out.println("=== Bank Account Management System ===");

        while (true) {
            System.out.println("\n1. Create a Bank Account");
            System.out.println("2. Display Account Details");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Check Account Balance");
            System.out.println("6. Exit");
            System.out.print("Choose Option: ");

            int choice;
            try {
                choice = sc.nextInt();
            } catch (Exception e) {
                System.out.println("Error: Please enter a valid number!");
                sc.nextLine();
                continue;
            }
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    // CREATE ACCOUNT
                    System.out.print("Enter Holder Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Account Number: ");
                    long accNo = sc.nextLong();
                    System.out.print("Enter Initial Balance: ");
                    double initBal = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Account Type (1-Savings / 2-Current): ");
                    int type = sc.nextInt();
                    sc.nextLine();

                    if (type == 1) {
                        account = new SavingsAccount(name, accNo, initBal);
                    } else {
                        account = new CurrentAccount(name, accNo, initBal);
                    }
                    System.out.println("Account Created Successfully!");
                    break;

                case 2:
                    if (account == null) System.out.println("Please create an account first!");
                    else account.displayAccountDetails();
                    break;

                case 3:
                    if (account == null) System.out.println("Please create an account first!");
                    else {
                        System.out.print("Enter Deposit Amount: ");
                        double dep = sc.nextDouble();
                        account.deposit(dep);
                    }
                    break;

                case 4:
                    if (account == null) System.out.println("Please create an account first!");
                    else {
                        System.out.print("Enter Withdraw Amount: ");
                        double wit = sc.nextDouble();
                        account.withdraw(wit);
                    }
                    break;

                case 5:
                    if (account == null) System.out.println("Please create an account first!");
                    else account.checkBalance();
                    break;

                case 6:
                    System.out.println("Thank You! Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice! Please choose between 1-6.");
            }
        }
    }
}