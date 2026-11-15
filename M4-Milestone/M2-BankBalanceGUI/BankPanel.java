/**
 * CSC372 Module 2 Critical Thinking - Creating a GUI Bank Balance Application
 * (rewritten with a different approach for the Module 4 Portfolio Milestone)
 * BankPanel: the whole bank-balance interface as one reusable JPanel. Each button has its
 * own handler method instead of one actionPerformed() that tests which button was pressed,
 * and the panel can be hosted by any window (here a JFrame; a JDialog would work the same).
 */
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class BankPanel extends JPanel {
    private final BankAccount account;
    private boolean balanceSet = false;

    private final JTextField startField = new JTextField(10);
    private final JTextField amountField = new JTextField(10);
    private final JLabel balanceLabel = new JLabel("Balance: not set", SwingConstants.CENTER);
    private final JButton setButton = new JButton("Set Balance");
    private final JButton[] actionButtons;

    public BankPanel(BankAccount account) {
        super(new BorderLayout(10, 10));
        this.account = account;
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JPanel inputPanel = new JPanel(new GridLayout(2, 3, 8, 8));
        inputPanel.add(new JLabel("Starting balance ($):"));
        inputPanel.add(startField);
        inputPanel.add(setButton);
        inputPanel.add(new JLabel("Amount ($):"));
        inputPanel.add(amountField);
        inputPanel.add(new JLabel());

        JPanel balancePanel = new JPanel(new BorderLayout());
        balancePanel.setBorder(BorderFactory.createTitledBorder("Account Balance"));
        balancePanel.add(balanceLabel, BorderLayout.CENTER);

        // One handler per button: each lambda names exactly what its button does.
        setButton.addActionListener(e -> setStartingBalance());
        JButton showButton = button("Show Balance", this::showCurrentBalance);
        JButton depositButton = button("Deposit", this::deposit);
        JButton withdrawButton = button("Withdraw", this::withdraw);
        actionButtons = new JButton[] {showButton, depositButton, withdrawButton};

        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 8, 8));
        for (JButton b : actionButtons) {
            b.setEnabled(false);   // nothing to show or change until a starting balance exists
            buttonPanel.add(b);
        }

        add(inputPanel, BorderLayout.NORTH);
        add(balancePanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private static JButton button(String text, Runnable handler) {
        JButton b = new JButton(text);
        b.addActionListener(e -> handler.run());
        return b;
    }

    private void setStartingBalance() {
        Double start = readAmount(startField, "starting balance");
        if (start == null) {
            return;
        }
        account.deposit(start);   // a new BankAccount starts at $0.00
        balanceSet = true;
        startField.setEditable(false);
        setButton.setEnabled(false);
        for (JButton b : actionButtons) {
            b.setEnabled(true);
        }
        balanceLabel.setText("Starting balance set. Select Show Balance to view it.");
    }

    private void showCurrentBalance() {
        showBalance("Current balance");
    }

    private void deposit() {
        Double amount = readAmount(amountField, "amount");
        if (amount != null) {
            account.deposit(amount);
            showBalance("Deposited " + BankAccount.formatMoney(amount) + ". Balance");
            amountField.setText("");
        }
    }

    private void withdraw() {
        Double amount = readAmount(amountField, "amount");
        if (amount == null) {
            return;
        }
        // BankAccount now reports a declined withdrawal itself, so the GUI no longer repeats the rule.
        if (account.withdrawal(amount)) {
            showBalance("Withdrew " + BankAccount.formatMoney(amount) + ". Balance");
        } else {
            showError("Withdrawal of " + BankAccount.formatMoney(amount) + " declined: insufficient funds.");
        }
        amountField.setText("");
    }

    public boolean isBalanceSet() {
        return balanceSet;
    }

    public double getBalance() {
        return account.getBalance();
    }

    // Parses a positive dollar amount from a field; shows an error and returns null otherwise.
    private Double readAmount(JTextField field, String name) {
        try {
            double value = Double.parseDouble(field.getText().trim());
            if (value > 0) {
                return value;
            }
            showError("The " + name + " must be greater than zero.");
        } catch (NumberFormatException ex) {
            showError("The " + name + " must be a number, for example 250.00.");
        }
        return null;
    }

    private void showBalance(String prefix) {
        balanceLabel.setText(prefix + ": " + BankAccount.formatMoney(account.getBalance()));
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Input error", JOptionPane.ERROR_MESSAGE);
    }
}
