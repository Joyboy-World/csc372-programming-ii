/**
 * CSC372 Module 1 Critical Thinking - Implementing a Superclass Bank Account
 * (revised for the Module 4 Portfolio Milestone)
 * CheckingAccount: inherits from BankAccount, adds an interest rate, and allows
 * overdraft withdrawals with a $30 overdraft fee.
 */
public class CheckingAccount extends BankAccount {
    private static final double OVERDRAFT_FEE = 30.0;
    private double interestRate;   // annual interest rate, as a percentage (e.g., 1.5 = 1.5%)

    public CheckingAccount(String firstName, String lastName, int accountID, double interestRate) {
        super(firstName, lastName, accountID);
        this.interestRate = interestRate;
    }

    public double getInterestRate() { return interestRate; }
    public void setInterestRate(double interestRate) { this.interestRate = interestRate; }

    // Processes a withdrawal. Unlike BankAccount, an overdraft is allowed: the balance goes
    // negative, a $30 fee is assessed, and the resulting negative balance is displayed.
    public void processWithdrawal(double amount) {
        requirePositive(amount);
        if (amount <= balance) {
            super.withdrawal(amount);   // inherited normal path
            System.out.printf("Withdrawal of $%.2f processed. Balance: %s%n", amount, formatMoney(balance));
        } else {
            balance -= amount + OVERDRAFT_FEE;
            System.out.printf("Withdrawal of $%.2f processed as an OVERDRAFT. Balance: %s. A $%.2f overdraft fee has been assessed.%n",
                    amount, formatMoney(balance), OVERDRAFT_FEE);
        }
    }

    // Overrides the inherited withdrawal() so a CheckingAccount allows overdrafts even when it is
    // used through a BankAccount reference (polymorphism): the call is routed to processWithdrawal().
    // A checking withdrawal always goes through, so it always returns true.
    @Override
    public boolean withdrawal(double amount) {
        processWithdrawal(amount);
        return true;
    }

    // Displays all superclass attributes plus the interest rate.
    public void displayAccount() {
        accountSummary();   // inherited: holder, ID, balance
        System.out.printf("Interest rate:  %.2f%%%n", interestRate);
    }
}
