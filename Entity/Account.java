//step 0
package Entity;

import java.lang.*;
import java.io.*;
import javax.swing.*;

//step 1
public class Account {
    //step 2 - variables
    private String name, accNumber, gender, accType, phone, balance, address;
    private File file;
    private FileWriter fwriter;

    //step 3 - constructor
    public Account(String name, String accNumber, String gender, String accType, String phone, String balance, String address) {
        this.name = name;
        this.accNumber = accNumber;
        this.gender = gender;
        this.accType = accType;
        this.phone = phone;
        this.balance = balance;
        this.address = address;
    }

    //step 4 - insert info
    public void insertInfo() {
        try {
            file = new File("./Data/accounts.txt");

            
            if (!file.exists()) {
                file.getParentFile().mkdirs();
                file.createNewFile();
            }

            
            fwriter = new FileWriter(file, true);

            fwriter.write("========================================\n");
            fwriter.write("Account Holder Name: " + name + "\n");
            fwriter.write("Account Number: " + accNumber + "\n");
            fwriter.write("Gender: " + gender + "\n");
            fwriter.write("Account Type: " + accType + "\n");
            fwriter.write("Phone Number: " + phone + "\n");
            fwriter.write("Balance: " + balance + "\n");
            fwriter.write("Address: " + address + "\n");
            fwriter.write("========================================\n\n");

            fwriter.flush();
            fwriter.close();

        } catch (IOException ioe) {
            ioe.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error occurs while saving account!");
        }
    }
}
