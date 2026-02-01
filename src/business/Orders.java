/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package business;

import static business.Customers.cus;
import static business.SetMenus.sm;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Customer;
import model.Order;
import model.SetMenu;
import tool.Acceptable;
import static tool.Inputter.input;

/**
 *
 * @author PC
 */
public class Orders extends HashMap<String, Order>{
    public static Orders ord = new Orders();

    public void placeNewOrder() {
        do{
            Order temp = new Order();
            String code = temp.getOrderCode();
            String cusId = input.inputOld("Enter Customer ID: ", Acceptable.CUS_ID_VALID, cus, 0);
            String menuId = input.inputOld("Enter Menu ID: ", Acceptable.MENU_ID_VALID, sm, 0);
            int numOfTable = Integer.parseInt(input.inputAndLoop("Enter Number Of Tables: ", Acceptable.POSITIVE_INT_VALID, 0));
            Date date = input.inputDate("Enter Event Date: ", Acceptable.DATE_FORM_VALID, 0);
            if(!checkDuplicate(code, cusId, menuId, numOfTable, date)) {
                ord.put(code, new Order(cusId, menuId, numOfTable, date));
                System.out.println("Updated Successfully!\n---------------------------------------------------------------------------------------------------------");
                displayOrder(ord.get(code));
            } else System.out.println("Duplicate data!");
        } while(input.conOrRet("[1] Continue Place New Order.\n[Other] Return Main Menu.\nEnter Your Option: "));
    }
    
    public boolean checkDuplicate(String code, String cusId, String menuId, int numOftable, Date date) {
        for(Order o : ord.values()) {
            if(o.getOrderCode().equalsIgnoreCase(code)&&o.getCustomerId().equalsIgnoreCase(cusId)&&o.getMenuId().equalsIgnoreCase(menuId)&&o.getNumOfTables()==numOftable&&o.getEventDate().equals(date)) {
                return true;
            }
        }
        return false;
    }   
    public void updateOrder() {
        do{
            String code = input.inputOld("Enter Order ID: ", "\\d+", ord, 0);
            String cusId = input.inputOld("Enter Customer ID: ", Acceptable.CUS_ID_VALID, cus, 1);
            if(cusId.equalsIgnoreCase("0")) cusId = ord.get(code).getCustomerId();
            String menuId = input.inputOld("Enter Menu ID: ", Acceptable.MENU_ID_VALID, sm, 1);
            if(menuId.equalsIgnoreCase("0")) menuId = ord.get(code).getMenuId();
            int numOfTable = Integer.parseInt(input.inputAndLoop("Enter Number Of Tables: ", Acceptable.POSITIVE_INT_VALID, 1));
            if(numOfTable == 0) numOfTable = ord.get(code).getNumOfTables();
            Date date = input.inputDate("Enter Event Date: ", Acceptable.DATE_FORM_VALID, 1);
            if(date==null) date = ord.get(code).getEventDate();
            if(!checkDuplicate(code, cusId, menuId, numOfTable, date)) {
                ord.put(code, new Order(cusId, menuId, numOfTable, date));
                System.out.println("Updated Successfully!\n---------------------------------------------------------------------------------------------------------");
            } else System.out.println("Duplicate data!");
        } while(input.conOrRet("[1] Continue Update Order.\n[Other] Return Main Menu.\nEnter Your Option: "));
    }
     public void displayOrder(Order order) {
        Customer c = cus.get(order.getCustomerId());
        SetMenu s = sm.get(order.getMenuId());
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        System.out.printf("---------------------------------------------------------------------------------------------------------\n"
                + "Customer order information [Order ID: %s]\n"
                + "Code          : %s\n"
                + "Customer name : %s\n"
                + "Phone number  : %s\n" 
                + "Email         : %s\n"
                + "\n---------------------------------------------------------------------------------------------------------\n"
                + "Code of Set Menu: %s\n"
                + "Set menu name   : %s\n"
                + "Event date      : %s\n"
                + "Number of tables: %d\n"
                + "Price           : %s\n"
                + "Ingredient      :\n%s\n"
                + "---------------------------------------------------------------------------------------------------------\n"
                + "Total cost      : %s Vnd\n"
                + "---------------------------------------------------------------------------------------------------------\n"
                , order.getOrderCode()
                , order.getCustomerId()
                , c.getName()
                , c.getPhone()
                , c.getEmail()
                , s.getMenuId()
                , s.getMenuName()
                , sdf.format(order.getEventDate())
                , order.getNumOfTables()
                , sm.formatPrice(s.getPrice())
                , sm.formatIngredient(s.getIngredient())
                , sm.formatPrice(s.getPrice()*order.getNumOfTables())
        );
    }
    
    
    public void loadFromFile(String path) {
            FileInputStream fi = null;
            ObjectInputStream ois = null;
        try {
            File f = new File(path);
            fi = new FileInputStream(f);
            ois = new ObjectInputStream(fi);
            while(true) {
                Order temp = new Order();
                temp = (Order) ois.readObject();
                ord.put(temp.getOrderCode(), temp);
            }
        } catch (EOFException ex) {
            System.out.println("Loaded orders from file!");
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
            for(Order c : ord.values()) {
                oss.writeObject(c);
            }
            System.out.println("Saved orders to file!");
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
