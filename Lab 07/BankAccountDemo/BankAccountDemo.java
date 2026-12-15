// Base class Account
class Account {
    protected int accountNumber;
    protected String holderName;

    public Account(int accountNumber, String holderName) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
    }

    public void displayDetails() {
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Holder Name    : " + holderName);
    }
}

// Derived class SavingsAccount
class SavingsAccount extends Account {
    int interestRate = 4;

    public SavingsAccount(int accountNumber, String holderName) {
        super(accountNumber, holderName);
    }

    @Override
    public void displayDetails() {
        System.out.println("--- Savings Account ---");
        super.displayDetails();
        System.out.println("Interest Rate  : " + interestRate + "%");
    }
}

// Derived class CurrentAccount
class CurrentAccount extends Account {
    int overdraftLimit = 5000;

    public CurrentAccount(int accountNumber, String holderName) {
        super(accountNumber, holderName);
    }

    @Override
    public void displayDetails() {
        System.out.println("--- Current Account ---");
        super.displayDetails();
        System.out.println("Overdraft Limit: Rs. " + overdraftLimit);
    }
}

// Main class to demonstrate upcasting and dynamic method dispatch
public class BankAccountDemo {
    public static void main(String[] args) {
        // Superclass reference holding a SavingsAccount object
        Account acc = new SavingsAccount(1001, "Rahul");
        acc.displayDetails();
        // Downcasting to access a member of the subclass
        System.out.println("Interest (via cast): " + ((SavingsAccount) acc).interestRate + "%");

        System.out.println();

        // Same reference now holding a CurrentAccount object
        acc = new CurrentAccount(1002, "Rohan");
        acc.displayDetails();
        System.out.println("Overdraft (via cast): Rs. " + ((CurrentAccount) acc).overdraftLimit);
    }
}
