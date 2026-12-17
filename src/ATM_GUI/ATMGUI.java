package ATM_GUI;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class ATMGUI extends JFrame implements ActionListener {
    private JTextField userField;
    private JPasswordField pinField;
    private JButton loginButton, depositButton, withdrawButton, balanceButton, logoutButton;
    private JLabel statusLabel;

    private double balance = 10000.0; // initial balance
    private boolean loggedIn = false;

    public ATMGUI() {
        setTitle("ATM Machine");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 2));

        add(new JLabel("Username:"));
        userField = new JTextField();
        add(userField);

        add(new JLabel("PIN:"));
        pinField = new JPasswordField();
        add(pinField);

        loginButton = new JButton("Login");
        loginButton.addActionListener(this);
        add(loginButton);

        depositButton = new JButton("Deposit");
        depositButton.addActionListener(this);
        depositButton.setEnabled(false);
        add(depositButton);

        withdrawButton = new JButton("Withdraw");
        withdrawButton.addActionListener(this);
        withdrawButton.setEnabled(false);
        add(withdrawButton);

        balanceButton = new JButton("Check Balance");
        balanceButton.addActionListener(this);
        balanceButton.setEnabled(false);
        add(balanceButton);

        logoutButton = new JButton("Logout");
        logoutButton.addActionListener(this);
        logoutButton.setEnabled(false);
        add(logoutButton);

        statusLabel = new JLabel("Welcome to ATM");
        add(statusLabel);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginButton) {
            String user = userField.getText();
            String pin = new String(pinField.getPassword());

            if (user.equals("admin") && pin.equals("1234")) {
                loggedIn = true;
                statusLabel.setText("Login successful!");
                enableButtons(true);
            } else {
                statusLabel.setText("Invalid credentials!");
            }
        } else if (e.getSource() == depositButton) {
            if (loggedIn) {
                String amountStr = JOptionPane.showInputDialog("Enter amount to deposit:");
                double amount = Double.parseDouble(amountStr);
                if (amount > 0) {
                    balance += amount;
                    statusLabel.setText("Deposited ₹" + amount);
                } else {
                    statusLabel.setText("Invalid amount");
                }
            }
        } else if (e.getSource() == withdrawButton) {
            if (loggedIn) {
                String amountStr = JOptionPane.showInputDialog("Enter amount to withdraw:");
                double amount = Double.parseDouble(amountStr);
                if (amount > 0 && amount <= balance) {
                    balance -= amount;
                    statusLabel.setText("Withdrew ₹" + amount);
                } else {
                    statusLabel.setText("Insufficient balance or invalid amount");
                }
            }
        } else if (e.getSource() == balanceButton) {
            if (loggedIn) {
                JOptionPane.showMessageDialog(this, "Current Balance: ₹" + balance);
            }
        } else if (e.getSource() == logoutButton) {
            loggedIn = false;
            statusLabel.setText("Logged out");
            enableButtons(false);
        }
    }

    private void enableButtons(boolean enable) {
        depositButton.setEnabled(enable);
        withdrawButton.setEnabled(enable);
        balanceButton.setEnabled(enable);
        logoutButton.setEnabled(enable);
    }

    public static void main(String[] args) {
        new ATMGUI();
    }
}

