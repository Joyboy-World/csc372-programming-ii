/**
 * CSC372 Module 1 Critical Thinking - Implementing a Superclass Bank Account
 * (revised for the Module 4 Portfolio Milestone)
 * BankAccount: the superclass. Holds the account holder's name, account ID, and balance.
 *
 * Design note: a plain BankAccount does not allow overdrafts; withdrawal() refuses any
 * amount larger than the balance. CheckingAccount (the subclass) is the account type that
 * allows overdrafts and charges the $30 fee.
 *
 * Milestone revisions: amounts are validated (no zero or negative deposits/withdrawals),
 * and withdrawal() reports success with a boolean instead of printing, so callers such as
 * the Module 2 GUI decide how to tell the user.
 */
public class BankAccount {
    private String firstName;
    private String lastName;
    private int accountID;
    protected double balance;   // protected so the subclass can apply overdraft rules directly

    // Constructor: initializes the balance to zero.
    public BankAccount() {
        balance = 0.0;
    }

    public BankAccount(String firstName, String lastName, int accountID) {
        this();
        this.firstName = firstName;
        this.lastName = lastName;
        this.accountID = accountID;
    }

    // Adds the parameter value to the existing balance.
    public void deposit(double amount) {
        requirePositive(amount);
        balance += amount;
    }

    // Subtracts the parameter value from the existing balance; refuses an overdraft.
    // Returns true if the withdrawal was made, false if it was declined.
    public boolean withdrawal(double amount) {
        requirePositive(amount);
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public int getAccountID() { return accountID; }
    public void setAccountID(int accountID) { this.accountID = accountID; }

    public double getBalance() { return balance; }

    // Prints all account information.
    public void accountSummary() {
        System.out.println("Account holder: " + firstName + " " + lastName);
        System.out.println("Account ID:     " + accountID);
        System.out.printf("Balance:        %s%n", formatMoney(balance));
    }

    // Formats a dollar amount so a negative balance reads -$70.00 rather than $-70.00.
    protected static String formatMoney(double amount) {
        return (amount < 0 ? "-$" : "$") + String.format("%.2f", Math.abs(amount));
    }

    // A deposit or withdrawal of zero or a negative amount would silently move money the wrong way.
    protected static void requirePositive(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero: " + amount);
        }
    }
}
