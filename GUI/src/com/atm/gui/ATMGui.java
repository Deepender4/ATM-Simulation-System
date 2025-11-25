package com.atm.gui;
import com.atm.dao.*;
import com.atm.model.*;
import com.atm.threads.*;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
public class ATMGui {
    private JFrame frame;
    private CardLayout cards;
    private JPanel cardPanel;
    private JTextField idField;
    private JPasswordField pinField;
    private JLabel statusLabel;
    private UserDAO userDAO = new UserDAO();
    private AccountDAO accountDAO = new AccountDAO();
    private TransactionDAO transactionDAO = new TransactionDAO();
    private Map<Integer, Account> accountCache = new ConcurrentHashMap<>();
    private BalanceSyncThread syncThread;
    private ReportGeneratorThread reportThread;
    public ATMGui() {
        frame = new JFrame("ATM Simulation - Advanced");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(520,360);
        cards = new CardLayout();
        cardPanel = new JPanel(cards);
        cardPanel.add(loginPanel(), "login");
        cardPanel.add(menuPanel(), "menu");
        frame.add(cardPanel);
        syncThread = new BalanceSyncThread(accountCache);
        syncThread.start();
        reportThread = new ReportGeneratorThread();
        reportThread.start();
    }
    public void show() { frame.setLocationRelativeTo(null); frame.setVisible(true); }
    private JPanel loginPanel() { JPanel p = new JPanel(new GridBagLayout()); GridBagConstraints c = new GridBagConstraints(); c.insets = new Insets(6,6,6,6); c.gridx=0; c.gridy=0; p.add(new JLabel("User ID:"), c); c.gridx=1; idField=new JTextField(10); p.add(idField,c); c.gridx=0; c.gridy=1; p.add(new JLabel("PIN:"),c); c.gridx=1; pinField=new JPasswordField(10); p.add(pinField,c); c.gridx=0; c.gridy=2; JButton loginBtn=new JButton("Login"); loginBtn.addActionListener(e->doLogin()); p.add(loginBtn,c); c.gridx=1; statusLabel=new JLabel(" "); p.add(statusLabel,c); return p; }
    private JPanel menuPanel() { JPanel p=new JPanel(new BorderLayout()); JPanel btns=new JPanel(new GridLayout(5,1,6,6)); JButton check=new JButton("Check Balance"); JButton deposit=new JButton("Deposit"); JButton withdraw=new JButton("Withdraw"); JButton history=new JButton("Transaction History"); JButton logout=new JButton("Logout"); check.addActionListener(e->showBalance()); deposit.addActionListener(e->deposit()); withdraw.addActionListener(e->withdraw()); history.addActionListener(e->showHistory()); logout.addActionListener(e->{ cards.show(cardPanel,"login"); }); btns.add(check); btns.add(deposit); btns.add(withdraw); btns.add(history); btns.add(logout); p.add(btns, BorderLayout.CENTER); return p; }
    private User currentUser; private Account currentAccount;
    private void doLogin(){ try{ int id=Integer.parseInt(idField.getText().trim()); String pin=new String(pinField.getPassword()).trim(); User u=userDAO.findById(id); if(u==null){ statusLabel.setText("User not found"); return; } if(!u.getPin().equals(pin)){ statusLabel.setText("Invalid PIN"); return; } currentUser=u; currentAccount=accountDAO.findById(u.getAccountId()); if(currentAccount!=null) accountCache.put(currentAccount.getAccountId(), currentAccount); statusLabel.setText("Welcome "+u.getName()); cards.show(cardPanel,"menu"); }catch(NumberFormatException nfe){ statusLabel.setText("Enter numeric ID"); }catch(Exception se){ statusLabel.setText("DB error"); } }
    private void showBalance(){ if(currentAccount==null) return; JOptionPane.showMessageDialog(frame,"Balance: ₹"+String.format("%.2f",currentAccount.getBalance())); }
    private void deposit(){ if(currentAccount==null) return; String s=JOptionPane.showInputDialog(frame,"Enter amount to deposit:"); try{ double amt=Double.parseDouble(s); currentAccount.deposit(amt); transactionDAO.create(new Transaction(0,currentAccount.getAccountId(),"DEPOSIT",amt,LocalDateTime.now())); JOptionPane.showMessageDialog(frame,"Deposit successful. New balance: ₹"+String.format("%.2f",currentAccount.getBalance())); }catch(Exception ex){ JOptionPane.showMessageDialog(frame,"Error: "+ex.getMessage()); } }
    private void withdraw(){ if(currentAccount==null) return; String s=JOptionPane.showInputDialog(frame,"Enter amount to withdraw:"); try{ double amt=Double.parseDouble(s); currentAccount.withdraw(amt); transactionDAO.create(new Transaction(0,currentAccount.getAccountId(),"WITHDRAW",amt,LocalDateTime.now())); JOptionPane.showMessageDialog(frame,"Withdrawal successful. New balance: ₹"+String.format("%.2f",currentAccount.getBalance())); }catch(Exception ex){ JOptionPane.showMessageDialog(frame,"Error: "+ex.getMessage()); } }
    private void showHistory(){ if(currentAccount==null) return; try{ java.util.List<Transaction> list = transactionDAO.findByAccount(currentAccount.getAccountId()); StringBuilder sb=new StringBuilder(); for(Transaction t: list) sb.append(t.getTimestamp()).append(" - ").append(t.getType()).append(" - ₹").append(t.getAmount()).append("\n"); JOptionPane.showMessageDialog(frame,sb.length()==0? "No transactions": sb.toString()); }catch(Exception e){ JOptionPane.showMessageDialog(frame,"Error fetching history"); } }
    public static void main(String[] args){ javax.swing.SwingUtilities.invokeLater(() -> new ATMGui().show()); }
}
