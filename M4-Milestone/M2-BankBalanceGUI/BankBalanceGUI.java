/**
 * CSC372 Module 2 Critical Thinking - Creating a GUI Bank Balance Application
 * (rewritten with a different approach for the Module 4 Portfolio Milestone)
 * BankBalanceGUI: a thin JFrame that hosts a BankPanel and owns the exit behavior.
 * The window, not the panel, decides what happens when the program closes.
 */
import java.awt.BorderLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class BankBalanceGUI extends JFrame {
    private final BankPanel bankPanel;

    public BankBalanceGUI() {
        super("Bank Balance");
        bankPanel = new BankPanel(new BankAccount("Theo", "Thomas", 1001));

        JButton exitButton = new JButton("Exit");
        exitButton.addActionListener(e -> exitWithSummary());

        add(bankPanel, BorderLayout.CENTER);
        add(exitButton, BorderLayout.SOUTH);

        // Closing the window with the X goes through the same exit summary as the Exit button.
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                exitWithSummary();
            }
        });

        setSize(640, 290);
        setLocationRelativeTo(null);
    }

    private void exitWithSummary() {
        String message = bankPanel.isBalanceSet()
                ? "Remaining balance: " + BankAccount.formatMoney(bankPanel.getBalance())
                : "No balance was set.";
        JOptionPane.showMessageDialog(this, message, "Goodbye", JOptionPane.INFORMATION_MESSAGE);
        dispose();
        System.exit(0);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BankBalanceGUI().setVisible(true));
    }
}
