//step 0
package Frame;

import Entity.*;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

//step 1
public class BankFrame extends JFrame implements ActionListener, MouseListener {

    //step 2 - variables
    private JPanel panel;
    private JLabel lblTitle;
    private JTextField tfName, tfAccNum, tfPhone, tfBalance, tfAddress;
    private JTextArea taRecords;
    private JButton btnSave, btnShow, btnRemove, btnExit;
    private JRadioButton rbMale, rbFemale;
    private JComboBox cbAccType;
    private ButtonGroup genderGroup;

    //step 3 - constructor
    public BankFrame() {
        //frame setup
        super("Bank Management System");
        this.setSize(900, 600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setLayout(null);

        //main panel
		panel = new JPanel();
		panel.setLayout(null);
		panel.setBackground(new Color(224, 229, 236));
		panel.setBounds(0, 0, 900, 600); 
		this.add(panel);
 

        //step 4 - title or logo
        try {
            ImageIcon icon = new ImageIcon("Picture\\logo.png");
            lblTitle = new JLabel(icon);
        } catch (Exception e) {
            lblTitle = new JLabel("Bank Management System", JLabel.CENTER);
            lblTitle.setFont(new Font("Cambria", Font.BOLD, 24));
        }
        lblTitle.setBounds(275, 10, 320, 100);
        panel.add(lblTitle);

        //step 5 - labels and textfields
        JLabel lblName = new JLabel("Name:");
        lblName.setBounds(40, 120, 150, 30);
        panel.add(lblName);

        tfName = new JTextField();
        tfName.setBounds(200, 120, 200, 30);
        panel.add(tfName);

        JLabel lblAccNum = new JLabel("Account Number:");
        lblAccNum.setBounds(40, 160, 150, 30);
        panel.add(lblAccNum);

        tfAccNum = new JTextField();
        tfAccNum.setBounds(200, 160, 200, 30);
        panel.add(tfAccNum);

        JLabel lblGender = new JLabel("Gender:");
        lblGender.setBounds(40, 200, 150, 30);
        panel.add(lblGender);

        rbMale = new JRadioButton("Male");
        rbFemale = new JRadioButton("Female");
        rbMale.setBackground(new Color(230, 247, 249));
        rbFemale.setBackground(new Color(230, 247, 249));
        rbMale.setBounds(200, 200, 80, 30);
        rbFemale.setBounds(280, 200, 100, 30);

        genderGroup = new ButtonGroup();
        genderGroup.add(rbMale);
        genderGroup.add(rbFemale);

        panel.add(rbMale);
        panel.add(rbFemale);

        JLabel lblAccType = new JLabel("Account Type:");
        lblAccType.setBounds(40, 240, 150, 30);
        panel.add(lblAccType);

        cbAccType = new JComboBox(new String[]{
            "Saving Account", "Fixed Deposit Account", "Business Account"
        });
        cbAccType.setBounds(200, 240, 200, 30);
        panel.add(cbAccType);

        JLabel lblPhone = new JLabel("Phone:");
        lblPhone.setBounds(40, 280, 150, 30);
        panel.add(lblPhone);

        tfPhone = new JTextField();
        tfPhone.setBounds(200, 280, 200, 30);
        panel.add(tfPhone);

        JLabel lblBalance = new JLabel("Balance:");
        lblBalance.setBounds(40, 320, 150, 30);
        panel.add(lblBalance);

        tfBalance = new JTextField();
        tfBalance.setBounds(200, 320, 200, 30);
        panel.add(tfBalance);

        JLabel lblAddress = new JLabel("Address:");
        lblAddress.setBounds(40, 360, 150, 30);
        panel.add(lblAddress);

        tfAddress = new JTextField();
        tfAddress.setBounds(200, 360, 200, 30);
        panel.add(tfAddress);

        //step 6 - text area for records
        taRecords = new JTextArea();
        taRecords.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(taRecords);
        scrollPane.setBounds(450, 120, 400, 300);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Account Records"));
        panel.add(scrollPane);

        //step 7 - buttons
        btnSave = new JButton("Save Account");
        btnShow = new JButton("Show Accounts");
        btnRemove = new JButton("Remove Account");
        btnExit = new JButton("Exit");

        btnSave.setBounds(60, 440, 130, 35);
        btnShow.setBounds(200, 440, 130, 35);
        btnRemove.setBounds(340, 440, 140, 35);
        btnExit.setBounds(490, 440, 130, 35);

        panel.add(btnSave);
        panel.add(btnShow);
        panel.add(btnRemove);
        panel.add(btnExit);

        //step 8 - add listeners
        btnSave.addActionListener(this);
        btnShow.addActionListener(this);
        btnRemove.addActionListener(this);
        btnExit.addActionListener(this);

        this.addMouseListener(this);
    }

    //step 9 - actionPerformed
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == btnSave) {
            saveAccount();
        } else if (ae.getSource() == btnShow) {
            showInfo();
        } else if (ae.getSource() == btnRemove) {
            removeAccount();
        } else if (ae.getSource() == btnExit) {
            int choice = JOptionPane.showConfirmDialog(this, "Do you want to Exit?", "Exit", JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        }
    }

    //step 10 - saveAccount
    private void saveAccount() {
        String name = tfName.getText();
        String accNum = tfAccNum.getText();
        String gender = rbMale.isSelected() ? "Male" : rbFemale.isSelected() ? "Female" : "";
        String accType = (String) cbAccType.getSelectedItem();
        String phone = tfPhone.getText();
        String balance = tfBalance.getText();
        String address = tfAddress.getText();

        if (name.isEmpty() || accNum.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name and Account Number are required!");
            return;
        }

        Account acc = new Account(name, accNum, gender, accType, phone, balance, address);
        acc.insertInfo();
        JOptionPane.showMessageDialog(this, "Account Saved Successfully!");
        clearFields();
    }

    //step 11 - showInfo
    private void showInfo() {
        try {
            File file = new File("./Data/accounts.txt");
            if (file.exists()) {
                BufferedReader br = new BufferedReader(new FileReader(file));
                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = br.readLine()) != null) {
                    sb.append(line).append("\n");
                }
                br.close();
                taRecords.setText(sb.toString());
            } else {
                JOptionPane.showMessageDialog(this, "No accounts file found!");
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error loading records: " + e.getMessage());
        }
    }

    //step 12 - removeAccount
    private void removeAccount() {
        String accNum = tfAccNum.getText().trim();
        if (accNum.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter an Account Number to remove!");
            return;
        }

        File file = new File("./Data/accounts.txt");
        if (!file.exists()) {
            JOptionPane.showMessageDialog(this, "No accounts file found!");
            return;
        }

        try {
            BufferedReader br = new BufferedReader(new FileReader(file));
            StringBuilder sb = new StringBuilder();
            String line;
            boolean skip = false;
            boolean removed = false;

            while ((line = br.readLine()) != null) {
                if (line.startsWith("Account Number: " + accNum)) {
                    skip = true;
                    removed = true;
                }
                if (skip && line.startsWith("========================================")) {
                    skip = false;
                    continue;
                }

                if (!skip) {
                    sb.append(line).append("\n");
                }
            }
            br.close();

            FileWriter fw = new FileWriter(file);
            fw.write(sb.toString());
            fw.close();

            if (removed) {
                JOptionPane.showMessageDialog(this, "Account removed successfully!");
                showInfo();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Account not found!");
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error removing account: " + e.getMessage());
        }
    }

    //step 13 - clear fields
    private void clearFields() {
        tfName.setText("");
        tfAccNum.setText("");
        genderGroup.clearSelection();
        cbAccType.setSelectedIndex(0);
        tfPhone.setText("");
        tfBalance.setText("");
        tfAddress.setText("");
    }

    //step 14 - mouse listener
    public void mouseClicked(MouseEvent e) {}
    public void mousePressed(MouseEvent e) {}
    public void mouseReleased(MouseEvent e) {}
    public void mouseEntered(MouseEvent e) {}
    public void mouseExited(MouseEvent e) {}
}
