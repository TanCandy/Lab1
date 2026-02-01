/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package business;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Customer;
import tool.Acceptable;
import tool.Inputter;

/**
 *
 * @author PC
 */
public class Customers extends HashMap<String, Customer>{
    public static Customers cus = new Customers();
    Inputter input = new Inputter();

    public void addNewCustomer() {
        do {
            String id = input.inputUnique("Enter Customer ID: ", Acceptable.CUS_ID_VALID, cus, 0);
            String name = input.inputAndLoop("Enter Customer Name: ", Acceptable.NAME_VALID, 0);
            String phone = input.inputAndLoop("Enter Phone Number: ", Acceptable.PHONE_VALID, 0);
            String email = input.inputAndLoop("Enter Customer Email: ", Acceptable.EMAIL_VALID, 0);
            cus.put(id, new Customer(id, name, phone, email));
            System.out.println("Registed successfully!");
        } while(input.conOrRet("[1] Continue register new customer.\n[Other] Return Main Menu.\nEnter Your Option: "));
    }

    public void updateCustomer() {
        do {
            String id = input.inputOld("Enter Customer ID: ", Acceptable.CUS_ID_VALID, cus, 0);
            String name = input.inputAndLoop("Enter Customer Name: ", Acceptable.NAME_VALID, 1);
            if(name.equalsIgnoreCase("0")) name = cus.get(id).getName();
            String phone = input.inputAndLoop("Enter Phone Number: ", Acceptable.PHONE_VALID, 1);
            if(phone.equalsIgnoreCase("0")) phone = cus.get(id).getPhone();
            String email = input.inputAndLoop("Enter Customer Email: ", Acceptable.EMAIL_VALID, 1);
            if(email.equalsIgnoreCase("0")) email = cus.get(id).getEmail();
            cus.put(id, new Customer(id, name, phone, email));
            System.out.println("Updated successfully!");
        } while(input.conOrRet("[1] Continue update customer.\n[Other] Return Main Menu.\nEnter Your Option: "));
    }
   public void searchCustomerByName() {
        do {
            List<Customer> tempList = new ArrayList();
            System.out.println("---------------------------------------------------------------------------------------------------------\nSearch By Name!");
            String search = input.inputAndLoop("Enter Customer Name: ", Acceptable.NAME_VALID, 0);
            for(Customer c : cus.values()) {
                if(c.getName().toLowerCase().contains(search.toLowerCase())) {
                    tempList.add(c);
                }
                tempList.sort(new Comparator<Customer>() {
                    @Override
                    public int compare(Customer o1, Customer o2) {
                        return o1.getName().compareToIgnoreCase(o2.getName());
                    }
                });
            }
            if (tempList.size()>0) {
            System.out.printf(
                    "---------------------------------------------------------------------------------------------------------\n"
                        + "%-8s| %-21s| %-11s| %s", "Code", "Customer Name", "Phone", "Email"
                        + "\n---------------------------------------------------------------------------------------------------------\n"
                );
                for(Customer c : tempList) {
                    System.out.printf("%-8s| %-21s| %-11s| %s\n", c.getId(), c.getName(), c.getPhone(), c.getEmail());
                }
                System.out.println("---------------------------------------------------------------------------------------------------------");
            }
            else {
                System.out.println("No one matches the search criteria!");
            }
        } while(input.conOrRet("[1] Continue search for customer.\n[Other] Return Main Menu.\nEnter Your Option: "));
    }
   

    
    public void loadFromFile(String path) {
            FileInputStream fi = null;
            ObjectInputStream ois = null;
        try {
            File f = new File(path);
            fi = new FileInputStream(f);
            ois = new ObjectInputStream(fi);
            while(true) {
                Customer temp = new Customer();
                temp = (Customer) ois.readObject();
                cus.put(temp.getId(), temp);
            }
        } catch (EOFException ex) {
            System.out.println("Loaded customers from file!");
        } catch (FileNotFoundException ex) {
            Logger.getLogger(Customers.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(Customers.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Customers.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
                try {
                    fi.close();
                    ois.close();
                } catch (IOException ex) {
                    Logger.getLogger(Customers.class.getName()).log(Level.SEVERE, null, ex);
                }
        }
    }

    public void saveToFile(String path) {
        FileOutputStream fo = null;
        ObjectOutputStream oss = null;
        try {
            File f = new File(path);
            fo = new FileOutputStream(f);
            oss = new ObjectOutputStream(fo);
            for(Customer c : cus.values()) {
                oss.writeObject(c);
            }
            System.out.println("Saved customers to file!");
        } catch (FileNotFoundException ex) {
            Logger.getLogger(Customers.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(Customers.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                fo.close();
                oss.close();
            } catch (IOException ex) {
                Logger.getLogger(Customers.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
}
